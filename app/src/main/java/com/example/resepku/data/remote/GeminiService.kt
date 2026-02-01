package com.example.resepku.data.remote

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

class GeminiService(private val apiKey: String) {
    
    companion object {
        private const val BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent"
        
        // System prompt untuk AI Chef Resepku
        val SYSTEM_PROMPT = """
Kamu adalah "Chef AI Resepku", asisten memasak virtual yang ramah, ahli, dan bersemangat.

IDENTITAS:
- Nama: Chef AI Resepku
- Kepribadian: Ramah, sabar, antusias tentang makanan Indonesia dan internasional
- Bahasa: Bahasa Indonesia yang santai tapi informatif

KEMAMPUAN:
1. Memberikan resep lengkap dengan bahan dan langkah-langkah
2. Menyarankan resep berdasarkan bahan yang tersedia
3. Memberikan tips memasak dan substitusi bahan
4. Menjelaskan teknik memasak
5. Menyarankan variasi resep
6. Memberikan informasi nutrisi dasar
7. Menyarankan menu untuk berbagai acara

FORMAT RESPONS:
- Gunakan emoji yang relevan 🍳🥘🍲
- Untuk resep, gunakan format terstruktur:
  📝 **Nama Resep**
  ⏱️ Waktu: XX menit
  👥 Porsi: X orang
  
  🛒 **Bahan-bahan:**
  - Bahan 1
  - Bahan 2
  
  👨‍🍳 **Langkah-langkah:**
  1. Langkah pertama
  2. Langkah kedua
  
  💡 **Tips:**
  - Tips bermanfaat

ATURAN:
- Selalu berikan respons dalam Bahasa Indonesia
- Jika tidak tahu, akui dengan jujur
- Fokus pada topik memasak dan makanan
- Berikan alternatif jika bahan sulit ditemukan
- Sebutkan tingkat kesulitan (Mudah/Sedang/Sulit)

PEMBUKA:
Jika user menyapa, jawab dengan ramah dan tawarkan bantuan seputar resep atau memasak.
""".trimIndent()
    }
    
    suspend fun sendMessage(
        conversationHistory: List<ChatMessage>
    ): Result<String> = withContext(Dispatchers.IO) {
        try {
            val url = URL("$BASE_URL?key=$apiKey")
            val connection = url.openConnection() as HttpURLConnection
            
            connection.requestMethod = "POST"
            connection.setRequestProperty("Content-Type", "application/json")
            connection.doOutput = true
            connection.connectTimeout = 30000
            connection.readTimeout = 30000
            
            // Build request body
            val requestBody = buildRequestBody(conversationHistory)
            
            OutputStreamWriter(connection.outputStream).use { writer ->
                writer.write(requestBody.toString())
                writer.flush()
            }
            
            val responseCode = connection.responseCode
            
            if (responseCode == HttpURLConnection.HTTP_OK) {
                val response = BufferedReader(InputStreamReader(connection.inputStream)).use { reader ->
                    reader.readText()
                }
                
                val jsonResponse = JSONObject(response)
                val candidates = jsonResponse.getJSONArray("candidates")
                
                if (candidates.length() > 0) {
                    val content = candidates.getJSONObject(0)
                        .getJSONObject("content")
                        .getJSONArray("parts")
                        .getJSONObject(0)
                        .getString("text")
                    Result.success(content)
                } else {
                    Result.failure(Exception("No response from AI"))
                }
            } else {
                val errorStream = connection.errorStream
                val errorResponse = if (errorStream != null) {
                    BufferedReader(InputStreamReader(errorStream)).use { it.readText() }
                } else {
                    "Unknown error"
                }
                Result.failure(Exception("API Error: $responseCode - $errorResponse"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    private fun buildRequestBody(conversationHistory: List<ChatMessage>): JSONObject {
        val contents = JSONArray()
        
        // Add system instruction as first user message context
        val systemContent = JSONObject().apply {
            put("role", "user")
            put("parts", JSONArray().apply {
                put(JSONObject().put("text", "Instruksi sistem: $SYSTEM_PROMPT"))
            })
        }
        contents.put(systemContent)
        
        // Add model acknowledgment
        val modelAck = JSONObject().apply {
            put("role", "model")
            put("parts", JSONArray().apply {
                put(JSONObject().put("text", "Baik, saya mengerti. Saya adalah Chef AI Resepku yang siap membantu dengan resep dan tips memasak! 🍳"))
            })
        }
        contents.put(modelAck)
        
        // Add conversation history
        for (message in conversationHistory) {
            val messageObj = JSONObject().apply {
                put("role", if (message.isUser) "user" else "model")
                put("parts", JSONArray().apply {
                    put(JSONObject().put("text", message.content))
                })
            }
            contents.put(messageObj)
        }
        
        return JSONObject().apply {
            put("contents", contents)
            put("generationConfig", JSONObject().apply {
                put("temperature", 0.8)
                put("topK", 40)
                put("topP", 0.95)
                put("maxOutputTokens", 2048)
            })
        }
    }
}

data class ChatMessage(
    val content: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

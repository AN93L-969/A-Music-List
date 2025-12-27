package com.angel.AMusicList.servicio;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

public class ConsultaGemini {

public static String obtenerDescripcion (String cantante) {
    //Bloque de código para usar la API de Google Gemini
    String modelo = "gemini-2.5-flash-lite";
    String prompt = "Busca una breve descripción que contenga un máximo de 255 caracteres del siguiente " +
            "cantante:: " + cantante;
    String apiKey = System.getenv("GEMINIAI_APIKEY");

    Client cliente = new Client.Builder().apiKey(apiKey).build();

    try {

        GenerateContentResponse respuesta = cliente.models.generateContent(
                modelo,
                prompt,
                null //Parametro para configuraciones adicionales
        );

        if (!respuesta.text().isEmpty()) {
            return respuesta.text();
        }

    }catch (Exception e) {
        System.out.println("\"Error al llamar a la API de Gemini para traducción: " + e.getMessage());
    }

    return null;

    //Bloque de código para usar la API de OpenAI de ChatGPT
//        OpenAiService service = new OpenAiService("");
//
//        CompletionRequest requisicion = CompletionRequest.builder()
//                .model("gpt-5.2")
//                .prompt("Busca una breve descripción que contenga un solo párrafo con un máximo de 6 líneas del " +
//            "siguiente cantante: " + cantante)
//                .maxTokens(1000)
//                .temperature(0.7)
//                .build();
//
//        var respuesta = service.createCompletion(requisicion);
//        return respuesta.getChoices().get(0).getText();
}
}

package com.example.chat_bot_v3.ui;

import android.os.Bundle;
import android.os.Handler;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.chat_bot_v3.R;
import com.example.chat_bot_v3.engine.ResponseEngine;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvChat;
    private EditText etUserInput;
    private ImageButton btnSend;
    private ChatAdapter adapter;
    private List<ChatMessage> chatMessages;

    private ResponseEngine responseEngine; //Motor de Reglas
    private Handler handler = new Handler(); // (Animacion para escribir....)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvChat = findViewById(R.id.rvChat);
        etUserInput = findViewById(R.id.etUserInput);
        btnSend = findViewById(R.id.btnSend);

        chatMessages = new ArrayList<>();
        adapter = new ChatAdapter(chatMessages);
        rvChat.setLayoutManager(new LinearLayoutManager(this));
        rvChat.setAdapter(adapter);

        responseEngine = new ResponseEngine(); // Inicializar el motor de reglas

        btnSend.setOnClickListener(v -> {
            String userMessage = etUserInput.getText().toString().trim();
            if (!userMessage.isEmpty()) {
                // Mostrar mensaje del usuario
                addMessage(new ChatMessage(userMessage, true));
                etUserInput.setText("");

                // Mostrar mensaje temporal "escribiendo... "
                ChatMessage typinMessaje = new ChatMessage("Escribiendo...", false);
                addMessage(typinMessaje);

                // Procesar respuesta del motor con retardo
                handler.postDelayed(() -> {
                    //Eliminar el mensaje "escribiendo..."
                    int typingIndex = chatMessages.indexOf(typinMessaje);
                    if (typingIndex >= 0){
                        chatMessages.remove(typingIndex);
                        adapter.notifyItemRemoved(typingIndex);
                    }

                    // Obtener respuestas real del motor
                    String botResponse = responseEngine.getResponse(userMessage);
                    addMessage(new ChatMessage(botResponse, false));

                },1200); // Tiempo de espera (1.2 segundos) para simular escritura
            }
        });
    }

    private void addMessage(ChatMessage message) {
        chatMessages.add(message);
        adapter.notifyItemInserted(chatMessages.size() - 1);
        rvChat.scrollToPosition(chatMessages.size() - 1);
    }
}
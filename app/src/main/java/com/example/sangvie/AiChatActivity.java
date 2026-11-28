package com.example.sangvie;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AiChatActivity extends AppCompatActivity {

    private EditText etMessage;
    private Button btnSend;
    private RecyclerView recyclerViewChat;
    private List<String> messageList;
    private ChatAdapter chatAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_chat);

        etMessage = findViewById(R.id.etMessage);
        btnSend = findViewById(R.id.btnSend);
        recyclerViewChat = findViewById(R.id.recyclerViewChat);

        messageList = new ArrayList<>();
        messageList.add("Bonjour ! Je suis votre assistant IA SangVie. Posez-moi vos questions sur le don de sang, la compatibilité sanguine ou les directives du CNTS en Tunisie. (Avertissement: Mes réponses ne remplacent pas un avis médical).");

        chatAdapter = new ChatAdapter(messageList);
        recyclerViewChat.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewChat.setAdapter(chatAdapter);

        btnSend.setOnClickListener(v -> {
            String question = etMessage.getText() != null ? etMessage.getText().toString().trim() : "";
            if (question.isEmpty()) return;

            messageList.add("Vous: " + question);
            chatAdapter.notifyItemInserted(messageList.size() - 1);
            etMessage.setText("");

            // Process AI response based on blood donation rules
            String response = generateAiResponse(question);
            messageList.add("IA: " + response);
            chatAdapter.notifyItemInserted(messageList.size() - 1);
            recyclerViewChat.scrollToPosition(messageList.size() - 1);
        });
    }

    private String generateAiResponse(String question) {
        String q = question.toLowerCase();
        if (q.contains("compatibilit") || q.contains("donner") || q.contains("groupe")) {
            return "En Tunisie, les règles de compatibilité du CNTS stipulent que le groupe O- est donneur universel (peut donner à tous), tandis que AB+ est receveur universel.";
        } else if (q.contains("delai") || q.contains("période") || q.contains("combien de fois")) {
            return "Selon le CNTS, un homme peut donner son sang tous les 2 mois (56 jours) et une femme tous les 3 mois (84 jours), jusqu'à 4 fois par an.";
        } else if (q.contains("urgence") || q.contains("malade") || q.contains("hopital")) {
            return "Pour toute urgence médicale ou assistance immédiate, veuillez contacter directement les services d'urgence ou le centre hospitalier le plus proche.";
        } else if (q.contains("bonjour") || q.contains("salut")) {
            return "Bonjour ! Comment puis-je vous aider concernant le don de sang aujourd'hui ?";
        } else {
            return "Je suis spécialisé exclusivement dans les questions relatives au don de sang et à la compatibilité sanguine en Tunisie. Pour toute autre question, veuillez consulter un professionnel de santé.";
        }
    }

    // Inner Adapter for Chat
    private static class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ChatViewHolder> {
        private final List<String> messages;

        public ChatAdapter(List<String> messages) {
            this.messages = messages;
        }

        @Override
        public ChatViewHolder onCreateViewHolder(android.view.ViewGroup parent, int viewType) {
            android.view.View view = android.view.LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chat_message, parent, false);
            return new ChatViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ChatViewHolder holder, int position) {
            holder.tvMessage.setText(messages.get(position));
        }

        @Override
        public int getItemCount() {
            return messages.size();
        }

        static class ChatViewHolder extends RecyclerView.ViewHolder {
            android.widget.TextView tvMessage;

            public ChatViewHolder(android.view.View itemView) {
                super(itemView);
                tvMessage = itemView.findViewById(R.id.tvMessage);
            }
        }
    }
}

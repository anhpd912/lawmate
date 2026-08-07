package com.example.rag_system.chat.internal;

import com.example.rag_system.chat.Intent;

public record IntentClassification(Intent intent, String reasoning) {}
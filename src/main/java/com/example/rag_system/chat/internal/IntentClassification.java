package com.example.rag_system.chat.internal;

public enum Intent {
	UNKNOWN,
	QUERY,
	COMMAND,
	OTHER
}

public record IntentClassification(Intent intent, String reasoning) {}
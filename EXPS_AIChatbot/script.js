const botKnowledge = {
    "java": "Java is a popular high-level, object-oriented programming language designed to have as few implementation dependencies as possible (WORA - Write Once, Run Anywhere).",
    "oop": "Object-Oriented Programming (OOP) in Java relies on 4 core concepts:\n1. Abstraction\n2. Encapsulation\n3. Inheritance\n4. Polymorphism",
    "feature": "Key features of Java include:\n• Platform Independent\n• Object-Oriented\n• Robust & Secure\n• Multithreaded Memory Management (Garbage Collection)",
    "variable": "Variables are containers for storing data values. In Java, types include: int, double, String, boolean, char, etc.",
    "array": "An Array in Java is an object which contains elements of a similar data type stored in contiguous memory locations.",
    "method": "A method is a block of code which only runs when it is called. You can pass data (parameters) into a method.",
    "hi": "Hello! Ready to discuss Java programming today?",
    "hello": "Hi there! What Java topics would you like to explore?",
    "help": "You can ask about topics like 'Java', 'OOPs', 'Features', 'Variables', 'Arrays', or click any suggestion chip above!",
    "who are you": "I am an intelligent Java Assistant developed for the EXPS Nexus Internship Project."
};

function sendMessage() {
    const inputField = document.getElementById("userInput");
    const userText = inputField.value.trim();

    if (userText === "") return;

    appendMessage(userText, "user-message");
    inputField.value = "";

    showTypingAndReply(userText);
}

function sendQuickMessage(text) {
    appendMessage(text, "user-message");
    showTypingAndReply(text);
}

function showTypingAndReply(userText) {
    const chatBox = document.getElementById("chatBox");
    
    // Typing indicator
    const typingElem = document.createElement("div");
    typingElem.classList.add("message", "bot-message", "typing-indicator");
    typingElem.innerText = "Nexus AI is typing...";
    typingElem.id = "typingIndicator";
    chatBox.appendChild(typingElem);
    chatBox.scrollTop = chatBox.scrollHeight;

    setTimeout(() => {
        const indicator = document.getElementById("typingIndicator");
        if (indicator) indicator.remove();

        const botReply = getBotResponse(userText.toLowerCase());
        appendMessage(botReply, "bot-message");
    }, 700);
}

function handleKeyPress(event) {
    if (event.key === "Enter") {
        sendMessage();
    }
}

function appendMessage(text, className) {
    const chatBox = document.getElementById("chatBox");
    const messageElement = document.createElement("div");
    messageElement.classList.add("message", className);
    messageElement.innerText = text;
    chatBox.appendChild(messageElement);
    chatBox.scrollTop = chatBox.scrollHeight;
}

function getBotResponse(input) {
    for (let key in botKnowledge) {
        if (input.includes(key)) {
            return botKnowledge[key];
        }
    }
    return "That's a good question! Try asking about Java, OOPs concepts, Features, Arrays, or type 'help'!";
}
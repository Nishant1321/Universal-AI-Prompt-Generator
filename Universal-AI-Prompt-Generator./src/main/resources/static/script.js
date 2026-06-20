const API_URL =
    "http://localhost:8080/api/aiprompt/aipromptgenerate";

async function generatePrompt() {

    const description =
        document.getElementById("description").value.trim();

    if (description === "") {
        alert("Please enter a short description.");
        return;
    }

    document.getElementById("loading")
        .classList.remove("hidden");

    document.getElementById("resultSection")
        .classList.add("hidden");

    try {

        console.log("Calling API:", API_URL);

        const response = await fetch(API_URL, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                description: description
            })
        });

        console.log("Response Status:", response.status);

        if (!response.ok) {
            throw new Error(
                "Server Error: " + response.status
            );
        }

        const data = await response.json();

        console.log("Response Data:", data);

        document.getElementById("result")
            .textContent = data.promptResponce;

        document.getElementById("resultSection")
            .classList.remove("hidden");

    } catch (error) {

        console.error("Error:", error);

        document.getElementById("result")
            .textContent =
            "❌ Error generating prompt. Please check backend logs.";

        document.getElementById("resultSection")
            .classList.remove("hidden");

    } finally {

        document.getElementById("loading")
            .classList.add("hidden");
    }
}

function clearData() {

    document.getElementById("description").value = "";

    document.getElementById("result").textContent = "";

    document.getElementById("resultSection")
        .classList.add("hidden");
}

function copyPrompt() {

    const promptText =
        document.getElementById("result").innerText;

    if (promptText.trim() === "") {
        alert("No prompt available to copy.");
        return;
    }

    navigator.clipboard.writeText(promptText)
        .then(() => {
            alert("✅ Prompt copied successfully!");
        })
        .catch(err => {
            console.error(err);
            alert("Failed to copy prompt.");
        });
}
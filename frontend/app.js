
const binList = document.getElementById("bin-list");
const message = document.getElementById("message");
const refreshButton = document.getElementById("refresh-btn");

async function loadBins() {
    message.textContent = "Loading bins...";
    binList.replaceChildren();

    try {
        const response = await fetch("/api/bins");

        if (!response.ok) {
            throw new Error("Failed to fetch bins");
        }

        const bins = await response.json();

        bins.forEach(bin => {
            const row = document.createElement("tr");

            const values = [
                bin.id,
                `${bin.fillLevel}%`,
                `${bin.weight} kg`,
                bin.needsCollection ? "Needs Collection" : "OK"
            ];

            values.forEach((value, index) => {
                const cell = document.createElement("td");
                cell.textContent = value;

                if (index === 3) {
                    cell.className = bin.needsCollection
                        ? "status warning"
                        : "status ok";
                }

                row.appendChild(cell);
            });

            binList.appendChild(row);
        });

        message.textContent = `${bins.length} bin(s) found.`;
    } catch (error) {
        message.textContent = "Cannot connect to the backend.";
        console.error(error);
    }
}

refreshButton.addEventListener("click", loadBins);

loadBins();

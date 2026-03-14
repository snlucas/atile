const API_URL = ENV.API_URL;

const ticketForm = document.getElementById('ticketForm');
const ticketsList = document.getElementById('ticketsList');
const feedbackDiv = document.getElementById('feedback');

ticketForm.addEventListener('submit', function (event) {
    event.preventDefault();
    createTicket();
});

async function loadTickets() {
    try {
        const response = await fetch(API_URL);

        if (!response.ok) throw new Error('Error fetching tickets');

        const tickets = await response.json();
        renderTickets(tickets);
    } catch (error) {
        showFeedback('Could not load tickets. Is the server running?');
    }
}

function renderTickets(tickets) {
    ticketsList.innerHTML = '';

    if (tickets.length === 0) {
        ticketsList.innerHTML = '<p>No tickets found.</p>';
        return;
    }

    tickets.forEach(ticket => {
        const ticketDiv = document.createElement('div');
        const createdAt = new Date(ticket.createdAt).toLocaleString('pt-BR');

        ticketDiv.innerHTML = `
            <h3>#${ticket.id} - ${ticket.title}</h3>
            <p><strong>Description:</strong> ${ticket.description}</p>
            <p><strong>Status:</strong> ${ticket.status}</p>
            <p><small>Created at: ${createdAt}</small></p>
            
            <button onclick="updateStatus(${ticket.id}, 'OPEN')">Mark OPEN</button>
            <button onclick="updateStatus(${ticket.id}, 'IN_PROGRESS')">Mark IN PROGRESS</button>
            <button onclick="updateStatus(${ticket.id}, 'CLOSED')">Mark CLOSED</button>
            <hr>
        `;

        ticketsList.appendChild(ticketDiv);
    });
}

async function createTicket() {
    const title = document.getElementById('title').value;
    const description = document.getElementById('description').value;

    const data = { title, description };

    try {
        const response = await fetch(API_URL, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(data)
        });

        if (response.ok) {
            showFeedback('Ticket created successfully!');
            ticketForm.reset();
            loadTickets();
        } else {
            throw new Error('Error creating ticket');
        }
    } catch (error) {
        showFeedback('Error communicating with the server.');
    }
}

async function updateStatus(id, newStatus) {
    try {
        const urlWithStatus = `${API_URL}/${id}?status=${newStatus}`;

        const response = await fetch(urlWithStatus, {
            method: 'PUT'
        });

        if (response.ok) {
            showFeedback(`Ticket #${id} status updated to ${newStatus}`);
            loadTickets();
        } else {
            throw new Error('Error updating status');
        }
    } catch (error) {
        showFeedback('Error updating status.');
    }
}

function showFeedback(message) {
    feedbackDiv.innerHTML = `<strong>Notice:</strong> ${message}`;
    feedbackDiv.style.display = 'block';

    setTimeout(() => {
        feedbackDiv.style.display = 'none';
        feedbackDiv.innerHTML = '';
    }, 4000);
}

loadTickets();
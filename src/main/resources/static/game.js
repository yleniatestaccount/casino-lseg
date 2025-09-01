let currentPlayer = null;
let players = [];

function renderGame(state) {
    // Dealer
    const dealer = state.dealer;
    document.getElementById('dealer-cards').innerHTML = dealer.hand.map(card => `<span class="card">${card.rank} ${card.suit}</span>`).join(' ');
    document.getElementById('dealer-score').textContent = `Score: ${dealer.score}`;

    // Players
    const playersArea = document.getElementById('players-area');
    playersArea.innerHTML = '';
    players = state.players;
    players.forEach((player, idx) => {
        const div = document.createElement('div');
        div.className = 'player-area';
        div.innerHTML = `<h2>${player.name}</h2>
            <div class="cards">${player.hand.map(card => `<span class="card">${card.rank} ${card.suit}</span>`).join(' ')}</div>
            <div>Score: ${player.score}</div>
            <div>Status: ${player.standing ? 'Standing' : 'Playing'}</div>
            <div>Result: ${player.result || ''}</div>`;
        div.onclick = () => selectPlayer(player.name);
        if (currentPlayer === player.name) div.style.border = '2px solid #ffd700';
        playersArea.appendChild(div);
    });
}

function selectPlayer(name) {
    currentPlayer = name;
    document.getElementById('hit-btn').disabled = false;
    document.getElementById('stand-btn').disabled = false;
    renderGame({ dealer: window.lastState.dealer, players: window.lastState.players });
}

async function startGame() {
    const names = document.getElementById('player-names').value.split(',').map(n => n.trim()).filter(n => n);
    const res = await fetch('/blackjack/start', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ players: names.length ? names : ['Player1'] })
    });
    const state = await res.json();
    window.lastState = state;
    currentPlayer = names[0] || 'Player1';
    renderGame(state);
    document.getElementById('hit-btn').disabled = false;
    document.getElementById('stand-btn').disabled = false;
    document.getElementById('message').textContent = '';
}

async function hit() {
    if (!currentPlayer) return;
    const res = await fetch(`/blackjack/hit/${currentPlayer}`, { method: 'POST' });
    const state = await res.json();
    window.lastState = state;
    renderGame(state);
    checkGameEnd(state);
}

async function stand() {
    if (!currentPlayer) return;
    const res = await fetch(`/blackjack/stand/${currentPlayer}`, { method: 'POST' });
    const state = await res.json();
    window.lastState = state;
    renderGame(state);
    checkGameEnd(state);
}

async function getState() {
    const res = await fetch('/blackjack/state');
    const state = await res.json();
    window.lastState = state;
    renderGame(state);
}

function checkGameEnd(state) {
    let allStanding = state.players.every(p => p.standing);
    if (allStanding) {
        document.getElementById('hit-btn').disabled = true;
        document.getElementById('stand-btn').disabled = true;
        document.getElementById('message').textContent = 'Game Over!';
    }
}

document.getElementById('deal-btn').onclick = startGame;
document.getElementById('hit-btn').onclick = hit;
document.getElementById('stand-btn').onclick = stand;
window.onload = getState;

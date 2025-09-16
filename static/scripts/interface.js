const table = document.getElementsByClassName("responses-table")[0];

export function createRow(result) {
    const newRow = table.insertRow(1);

    const rowX = newRow.insertCell(0);
    const rowY = newRow.insertCell(1);
    const rowR = newRow.insertCell(2);
    const rowTime = newRow.insertCell(3);
    const rowExecTime = newRow.insertCell(4);
    const rowResult = newRow.insertCell(5);

    rowX.innerText = result.x;
    rowY.innerText = result.y;
    rowR.innerText = result.r;
    rowTime.innerText = result.time;
    rowExecTime.innerText = result.executionTime;
    rowResult.innerText = result.result;
}

export function setPointer(x, y, r, success) {

    let parent = document.getElementsByClassName("svg")[0]

    parent.innerHTML += `
        <circle id="pointer" r="5" cx="${x * 60 * 2 / r + 150}" cy="${-y * 60 * 2 / r + 150}" fill-opacity="0.9" fill="${success ? '#09a53d' : '#a50909'}" stroke="firebrick"></circle>
    `

}

export function clear() {
    let parent = document.getElementsByClassName("svg")[0]
    parent.innerHTML = `
        <line x1="0" y1="150" x2="300" y2="150" stroke="#000720"></line>
        <line x1="150" y1="0" x2="150" y2="300" stroke="#000720"></line>

        <line x1="270" y1="148" x2="270" y2="152" stroke="#000720"></line>
        <text x="265" y="140">R</text>
        <line x1="210" y1="148" x2="210" y2="152" stroke="#000720"></line>
        <text x="200" y="140">R/2</text>
        <line x1="90" y1="148" x2="90" y2="152" stroke="#000720"></line>
        <text x="75" y="140">-R/2</text>
        <line x1="30" y1="148" x2="30" y2="152" stroke="#000720"></line>
        <text x="20" y="140">-R</text>

        <line x1="148" y1="30" x2="152" y2="30" stroke="#000720"></line>
        <text x="156" y="35">R</text>
        <line x1="148" y1="90" x2="152" y2="90" stroke="#000720"></line>
        <text x="156" y="95">R/2</text>
        <line x1="148" y1="210" x2="152" y2="210" stroke="#000720"></line>
        <text x="156" y="215">-R/2</text>
        <line x1="148" y1="270" x2="152" y2="270" stroke="#000720"></line>
        <text x="156" y="275">-R</text>

        <polygon points="300,150 295,155 295, 145" fill="#000720" stroke="#000720"></polygon>
        <polygon points="150,0 145,5 155,5" fill="#000720" stroke="#000720"></polygon>

        <polygon points="150,150 30,150, 150,210" fill-opacity="0.4" stroke="navy" fill="blue"></polygon>
        <rect x="90" y="30" width="60" height="120" fill-opacity="0.4" stroke="navy" fill="blue"></rect>
        <path d="M 150 210 A 60 60 0 0 0 210 150 L 150 150 Z" fill-opacity="0.4" stroke="navy" fill="blue"/>
    `
}

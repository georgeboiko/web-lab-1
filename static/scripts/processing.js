import {createRow} from './interface.js'
import {setPointer} from './interface.js'
import {clear} from './interface.js'

class Result {
    constructor(isValid, number, msg) {
        this.number = number
        this.isValid = isValid
        this.msg = msg
    }
}

export function preprocess(arrX, arrY, arrR){
    clear()
    for (const x of arrX) {
        for (const y of arrY) {
            for (const r of arrR) {
                process(x,y,r)
            }
        }
    }
}

export async function process(x, y, r){
    const params = new URLSearchParams()
    params.set("x", x)
    params.set("y", y)
    params.set("r", r)

    const response = await fetch("/fcgi-bin/app.jar?" + params.toString())

    const tableRow = {
        x: x,
        y: y,
        r: r,
        time: "",
        executionTime: "",
        result: false
    }

    if (response.ok) {
        const data = await response.json()
        console.log(data)
        tableRow.executionTime = `${data.executionTime} ns`
        tableRow.time = new Date(data.time).toLocaleString()
        tableRow.result = data.result.toString()
        setPointer(x, y, r, data.result)

    } else if (response.status === 400) {

        const data = await response.json()

        tableRow.executionTime = "N/A"
        tableRow.time = new Date(data.time).toLocaleString()
        tableRow.result = `error: ${data.msg}`
    } else {
        tableRow.time = "N/A"
        tableRow.executionTime = "N/A"
        tableRow.result = "error"
    }

    update(tableRow)
}

export function get(parent, element, left, right, errorMsg){
    try{
        const form = document.getElementsByClassName(parent)[0]
        let values = Array.from(form.querySelectorAll(element)).map(elem => elem.value.replace(",", "."))

        for (const elem of values) {
            if (!validate(elem, left, right)) return new Result(false, null, errorMsg)
        }

        return new Result(true, values, "ok")
    } catch (err) {
        return new Result(false, null, "values can't be empty")
    }
}

function validate(num, left, right) {
    if (num === undefined) return false
    let val = parseFloat(num)
    if (isNaN(val) || !isFinite(val)) return false
    if (val < left || val > right) return false
    return true
}

function update(tableRow){
    const prevResults = JSON.parse(localStorage.getItem("results") || "[]");
    localStorage.setItem("results", JSON.stringify([tableRow, ...prevResults]));
    createRow(tableRow)
}
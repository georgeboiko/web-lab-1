import {showError} from './error.js'
import {createRow} from './interface.js'
import {preprocess} from './processing.js'
import {get} from './processing.js'

window.onload = function(){

    const prevResults = JSON.parse(localStorage.getItem("results") || "[]");

    prevResults.reverse().forEach(result => {
        createRow(result)
    });
}

document.getElementsByClassName("submit-button")[0].onclick = function () {
    let x = get("input-x", "input[type=checkbox]:checked", -3, 5, "value between -3 and 5")
    let y = get("input-y", "input[type=number]", -3, 5, "value between -3 and 5")
    let r = get("input-r", "input[type=checkbox]:checked", 1, 5, "value between 1 and 5")

    if (!(x.isValid && y.isValid && r.isValid)) {
        let errors = "errors"
        if (!x.isValid) errors += "\n X " + x.msg
        if (!y.isValid) errors += "\n Y " + y.msg
        if (!r.isValid) errors += "\n R " + r.msg
        showError(errors)
        return
    }

    preprocess(x.number, y.number, r.number)
}

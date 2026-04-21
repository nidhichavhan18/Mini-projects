var a = parseInt(prompt("enter the your marks"));
var result;
if (a >= 0 && a <= 100) {
    if (a <= 100 && a > 90) {
        result = "your grade is 'A' ";
    }
    else if (a <= 90 && a > 80) {
        result = "your grade is 'B' ";

    }
    else if (a <= 80 && a > 70) {
        result = "your grade is 'C' ";

    }
    else if (a <= 70 && a > 60) {
        result = "your grade is 'D' ";

    }
    else {
        result = "you fail ";

    }
}
else{
    result = "invalid marks ";
}
console.log(result);
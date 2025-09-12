// Estrutura condicional
if (true){
    console.log ("Sou um if")
}
if (false){

}else {
    console.log("Sou um else")
}

if(false) {

}else if(true){
    console.log("Sou um else if")
}

if(!false){
    console.log("Sou um if invertido")
}

let op = 1;
switch (op){
    case 0:
        console.log("sou a opção 1")
        break;

    case 1:
        console.log("sou a opção 2")
        break;

    case 2:
        console.log("sou a opção 3")
        break;
    default:
        console.log("Nenhuma opção")
        break;
}

// ; é indicação de um fim do comando(ou instrução)
// Porem com a quebra -linha não é mais necessario colocar o ;
// Em algumas situações ainda é obrigatorio colocar o ;

// Ternario ?: é uma simplificação de if-else

let idade = 18;
let res = idade> 18 ? "Maior idade" : "Menor idade"
console.log(res)
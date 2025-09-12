//  Declarações de variaveis em js
// var
// const
// let

var idade = 27
let idade = 31
const cidade = "São paulo"

console.log(idade,nome,cidade)

//  é permitido definir a variavel uma unica vez dentro do bloco de codigo

// Toda vez que declara é necessario 

//  no var nao é respeitado o escopo de um bloco de codigo

if(true) {
    // Re-declarando a mesma variavel de escopo principal
    var idade = 18;
    console.log ("Linha 23"+idade)
}
console.log ("Linha 25" +idade)

if(true) {
    // re-declarando a mesma variavel com o escopo sendo respeitado
    let idade = 19;
    console.log(idade)
}
console.log ("Linha 32" + idade)
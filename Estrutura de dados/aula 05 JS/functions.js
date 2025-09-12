//  As funções são necessrias para criar sub-blocos
// function nome(paramentro) (bloco-code)

function ola(){
    console.log("Ola mundo em JS com função")
}

// Chamando a função para executar
ola()

function soma(v1,v2){
    let res = v1+v2;
    console.log(res)
}
soma()
// Função com valor padrao no parametro
function subtração(v1=10,v2){
    let res = v1 - v2;
    console.log(res)
}

// Função com retorno
function multiplicacao(v1,v2){
    return v1*v2;
    
}

// Função anonima
let divisao = function (v1,v2){
    return v1/v2
}

// Função anonima com seta
let maior = (v1,v2)=> {
    return v1>v2 
}

console.log(multiplicacao)
console.log(maior)
console.log(divisao)
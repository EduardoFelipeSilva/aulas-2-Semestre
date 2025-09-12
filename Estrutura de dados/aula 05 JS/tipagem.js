// Tipagens de variaveis no JS sao interpretadas

let idade = 30 // int
let nome = "Eduardo" // String
let cidade = 'São Paulo' // String
let altura = 1.70 // double ou number
let v = true // boolean
let f = false // boolean
let vazio = null // Vazio
let indef // indefinido, nao declarar uma tipagem o js ira 
// assumir undefined que não é o mesmo que vazio

console.log(typeof(idade)+ ": "+idade)
console.log(typeof(nome)+ ": "+nome)
console.log(typeof(cidade)+ ": "+cidade)
console.log(typeof(altura)+ ": "+altura)
console.log(typeof(v)+ ": "+v)
console.log(typeof(f)+ ": "+f)
console.log(typeof(vazio)+ ": "+vazio)
console.log(typeof(indef)+ ": "+indef)

// Objeto anonimo -> é um objeto que nao tem referencia a uma classe

let aluno = {
    nome: 'Eduardo Felipe',
    curso: 'ADS',
    faculdade: 'Fatec'
}
console.log(aluno)

// Objeto com sub-objeto (ou objeto animado)

let aluno_2 = {
    nome: "Davi",
    curso: "ADS",
    faculdade: "Fatec",
    endereco:{
        rua:"Rua da gota",
        cidade:"Guianazes",
        bairro:"jardim do guianazses"
    }
}
console.log(aluno_2)

// Array
var cores = ['azul','amarelo','vermelho','Roxo','Preto','Branco']
console.log(cores)
// Criando uma Array
let carro = ['Gol','Corsa','Palio','Kwid','Mobi','Hb20','Onix'
    ,'KA']

// Criando uma Array e inicializando com valores com Array ()

let marcas = new Array('Fiat','Ford','jeep')

// Criando um Array vazio
let acessorios = []
// ou
let categoria = new Array();

// Criar uma Array com valor fixo
let cor = Array(5)
console.log('Vetor Carro: '+carro)
console.log('Vetor Marcas: '+marcas)
console.log('Vetor Acessorios: '+acessorios)
console.log('Vetor Categorias: '+categoria)
console.log('Vetor Cor: '+cor)

// adicionar um novo elemento no final da Array ->PUSH
carro.push('Logan')
console.log('Push: '+carro)

// adicionar um novo elemento no inicio da Array ->UNSHIFT
carro.unshift('Compass')
console.log('Unshift: '+carro)

// Remover um elemento no final da Array ->POP
carro.pop()
console.log('Pop: '+carro)

// Remover um elemento no inicio da Array ->SHIFT
carro.shift()
console.log('Shift: '+carro)

// Remover um elemento atraves de sua posição ->Splice
carro.splice(1,1) // Remove 1 elemento a partir do index 1
console.log('Splice: '+carro)

// Remover um elemento atraves de um valor especifico -> FILTER
carro = carro.filter(f=> f!='Hb20')// Tudo diferente de hb20 permanece
console.log('Filter: '+carro)

// Substituir um elemento ->SPLICE
carro = carro.splice(0,5,'Gol')
console.log('splice: '+carro)

// Convertendo um Array para uma String
let texto = carro.join(',')
console.log('Join: '+texto)

// Localizar um elemento na Array ->FIND
let localiza = carro.find(x=> x == 'Gol');
console.log('Find:'+localiza)

// Includes
let existe =  carro.includes('Gol')
console.log('Include: '+existe)

// Ordenar uma Array em crescente (A-Z ou N-10) ->SORT
carro.sort()
console.log('sort: '+carro)

// Ordenar uma Array em decrescente (Z-A ou N-0)->Reverse
carro.reverse()
console.log('Reverse: '+carro)

let numero= [1,2,3,4,5,6,7,8,9]
let dobra = numero.map(x=> x*2)
console.log('map e conta direto do Array: '+dobra)

// Array mesclado
let mesclado = ['Ford','Ka', 123, true, null, false,
    {cor: 'verde'}]
    console.log('Array mesclado: '+mesclado)

    // Array de objetos

let aluno = [
    {nome: 'giovana',idade:22},
    {nome: 'Yago',idade:21},
    {nome: 'edu',idade:27}
]
console.log('Array de objetos: '+aluno)

// Acesso direto com array simples
console.log('Acesso direto ao Array: '+carro[1])
console.log('Acesso direto ao Array: '+carro[2])
let veiculo = carro[3]
console.log('pegando um valor do Array: '+veiculo)

console.log('Recuperando tudo: '+aluno[0]) //Recuperando o objeto por completo
console.log('Recuperando um atributo: '+aluno[0].nome)// Recuperando o valor do atributo dentor do objeto

// O tamanho do vetor
console.log('Tamanho do vetor: '+carro.length)
// Percorrendo uma Array
// For tradicional
for (let i=0; i<carro.length;i++){
    console.log('Percorrendo o vetor: '+carro[i])
}
// forEach
for(let c of carro){
    console.log('Percorrendo o vetor com forEach: '+c)
}
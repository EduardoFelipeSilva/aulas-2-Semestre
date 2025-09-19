// Criando uma Matriz com []
let matriz = [[1,2,3],[4,5,6],[7,8,9]]
console.log(matriz)

// Acessando uma matriz diretamente
console.log(matriz[0][0])
console.log(matriz[0][1])
console.log(matriz[0][2])

// Percorrendo uma Matriz com For
// 1º For -> Linha
// 2º for -> Coluna

for (let l= 0; l<matriz.length;l++){
    for(c=0; c<matriz[l].length;c++){
        console.log(matriz[1][c])
    }
}

// Percorrendo uma Matriz com ForEach

matriz.forEach((linha, i)=>{
    linha.forEach((coluna,valor)=>{
        console.log(valor)
    })
})

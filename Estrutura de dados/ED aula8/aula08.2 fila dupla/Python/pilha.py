from collections import deque

#Criando a pilha utilizando o deque

pilha = deque

#Adicionando elementos na pilha
pilha.append("Prato azul")
pilha.append("Prato Laranja")
pilha.append("Prato Vermelho")
pilha.append("Prato Verde")

print(pilha)

#Removendo elementos: pop() remover no inicio LIFO
pilha.pop()
print(pilha)


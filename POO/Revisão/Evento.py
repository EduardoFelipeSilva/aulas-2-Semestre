while True:
    aumentoXp, valorXp = map(int, input().split())
    if aumentoXp == 0 and valorXp == 0:
        break
    valorMonstro = aumentoXp * valorXp
    print(valorMonstro)
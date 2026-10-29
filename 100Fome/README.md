# 100Fome — estrutura inicial em Java

Projeto acadêmico de Programação Orientada a Objetos: marketplace de delivery inspirado no iFood.

## Requisitos
- Java 17 ou superior
- Git

## Como executar
No terminal, dentro da pasta do projeto:

```bash
javac -d out $(find src -name "*.java")
java -cp out br.com.cemfome.app.Main
```

No Windows PowerShell, se o comando `find` não funcionar, compile pelo IntelliJ IDEA/Eclipse ou use:

```powershell
Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName } | Out-File fontes.txt
javac -d out @fontes.txt
java -cp out br.com.cemfome.app.Main
```

## Conceitos de POO demonstrados
- Encapsulamento: atributos privados e métodos públicos.
- Herança: `Cliente`, `Restaurante`, `Entregador` e `Administrador` herdam de `Usuario`.
- Abstração: `Usuario` é uma classe abstrata.
- Interface e polimorfismo: `FormaPagamento` é implementada por `PagamentoPix` e `PagamentoDinheiro`.

O fluxo demonstrado cria um cliente, um restaurante e um produto, monta um pedido, processa um pagamento simulado e atualiza o status do pedido. Não há integração com pagamentos reais.

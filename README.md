# Calculadora Android em Kotlin

Uma aplicação **calculadora simples** desenvolvida em **Kotlin** para Android, permitindo realizar operações básicas como soma, subtração, multiplicação e divisão. O projeto utiliza **View Binding** e a biblioteca [exp4j](https://www.objecthunter.net/exp4j/) para avaliar expressões matemáticas.

---

## Demonstração

> Você pode substituir os links abaixo pelas capturas de tela ou GIFs do seu app em ação.

![Tela inicial da calculadora](C:\Users\Bruno\StudioProjects\Calculadora\app\src\main\res\drawable\Captura de tela 2025-12-01 115451.png)  
*Tela inicial com números e operadores*

![Exemplo de cálculo](C:\Users\Bruno\StudioProjects\Calculadora\app\src\main\res\drawable\Captura de tela 2025-12-01 115523.png)  
*Exemplo de operação: 7 + 8 = 15*

![Resultado como inteiro](C:\Users\Bruno\StudioProjects\Calculadora\app\src\main\res\drawable\Captura de tela 2025-12-01 115538.png)  
*Resultados inteiros exibidos com casas decimais*

> Opcional: um GIF animado mostrando cliques e cálculo pode ser colocado assim:  
`![GIF da calculadora](imagens/demo_calculadora.gif)`

---

## Funcionalidades

- Números de 0 a 9.
- Operações básicas: `+`, `-`, `X` (multiplicação) e `/`.
- Suporte a números decimais.
- Botão `=` para calcular a expressão.
- Resultado exibido como **inteiro quando não há casas decimais**.
- Botão `AC` para limpar toda a entrada.
- Botão `Del` para apagar o último caractere.
- Tratamento de erros em expressões inválidas.

---

## Tecnologias Utilizadas

- **Kotlin** – Linguagem principal.
- **Android Studio** – IDE de desenvolvimento.
- **View Binding** – Para acessar elementos da UI de forma segura.
- **exp4j** – Biblioteca para avaliação de expressões matemáticas.

---

## Estrutura do Código

- `MainActivity.kt` – Lógica da calculadora e eventos de clique.
- `activity_main.xml` – Layout da interface com botões e TextView.
- `ActivityMainBinding` – Gerado pelo View Binding para acessar elementos da UI.

---

## Como Usar

1. Abra o projeto no Android Studio.
2. Adicione a dependência do **exp4j** no `build.gradle (Module)`:

```gradle
dependencies {
    implementation 'net.objecthunter:exp4j:0.4.8'
}

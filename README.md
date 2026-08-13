# 📱 Calculadora Android em Kotlin

Uma aplicação **calculadora simples e intuitiva**, desenvolvida em **Kotlin** para Android. O projeto foi criado com foco em boas práticas de programação, utilizando **View Binding** para a interface e a biblioteca **exp4j** para garantir cálculos matemáticos precisos.

---

## 🎥 Demonstração em Ação

<img src="/imagens/calculadoraSimples-ezgif.com-video-to-gif-converter.gif" width="320" alt="Demonstração da calculadora rodando em loop">

---

## ✨ Funcionalidades

- ✅ **Entrada numérica:** Botões de `0` a `9`.
- ✅ **Operações matemáticas:** Soma (`+`), Subtração (`-`), Multiplicação (`×`) e Divisão (`/`).
- ✅ **Números decimais:** Suporte completo para cálculos com vírgula/ponto.
- ✅ **Resultados inteligentes:** O app exibe o resultado como **número inteiro** sempre que não houver casas decimais (ex: `7 + 1` exibe `8`, e não `8.0`).
- ✅ **Botão `AC` (All Clear):** Limpa toda a tela e reinicia a expressão.
- ✅ **Botão `Del` (Backspace):** Remove o último caractere digitado.
- ✅ **Tratamento de erros:** Bloqueia expressões inválidas e evita que o app feche inesperadamente.

---

## 🛠️ Tecnologias e Ferramentas

| Tecnologia | Finalidade |
| :--- | :--- |
| **Kotlin** | Linguagem principal do projeto. |
| **Android Studio** | Ambiente de Desenvolvimento Integrado (IDE). |
| **View Binding** | Substitui o `findViewById`, tornando o código mais seguro e limpo. |
| **exp4j** | Biblioteca externa especializada em avaliar expressões matemáticas complexas. |

---

## 📂 Estrutura do Projeto

```bash
📦 app
 ┣ 📂 src/main/java/com/example/calculadora
 ┃ ┗ 📜 MainActivity.kt        # Lógica principal, eventos de clique e cálculos
 ┣ 📂 src/main/res/layout
 ┃ ┗ 📜 activity_main.xml      # Design da interface (botões, display e estilos)
 ┗ 📂 videos                    # Pasta onde o vídeo de demonstração está salvo
   ┗ 📜 demonstracao.mp4
```

---

## 🚀 Como executar o projeto

1. **Clone este repositório**:
```bash
   git clone https://github.com/seu-usuario/nome-do-repositorio.git
```
2. **Abra a pasta do projeto no Android Studio.**

3. **Adicione a dependência da biblioteca exp4j no arquivo build.gradle do módulo (app):**

```
gradle
dependencies {
    implementation 'net.objecthunter:exp4j:0.4.8'
}
```
4. **Clique em "Sync Now" para baixar a biblioteca.**

5. **Conecte um dispositivo físico ou inicie um emulador e pressione o botão Run (triângulo verde) para instalar o app.**

---

## 🧠 Melhorias Futuras (Sugestões para evoluir o app)
- [ ]  Adicionar suporte a parênteses para cálculos mais elaborados.
- [ ]  Implementar modo escuro (Dark Mode) seguindo as diretrizes do Material Design.
- [ ]  Criar um histórico de cálculos recentes.
- [ ]  Adicionar animações sutis ao pressionar os botões.

---

## 📄 Licença
Este projeto está sob a licença MIT. Sinta-se totalmente à vontade para estudar, modificar, compartilhar e usar este código como base para seus próprios projetos.

Desenvolvido com ❤️ por Bruno Barbosa Vicente

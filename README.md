
NanoFiapProdutos
=================

Projeto Java simples para cadastro de categorias e produtos (Swing + repositórios em memória).

Como compilar e executar

1. Compilar todas as classes:

```bash
javac -d bin $(find src -name "*.java")
```

2. Executar a aplicação principal (GUI):

```bash
java -cp bin br.com.fiap.produtos.App
```

3. Executar o teste rápido sem GUI:

```bash
java -cp bin br.com.fiap.produtos.TestRunner
```

Compatibilidade Java

- O código foi ajustado para ser compatível com Java 8 (troquei sintaxe não compatível e substituí APIs que exigem versões mais novas).
- Se sua IDE mostra muitos "problemas" (por exemplo, 93), provavelmente o JDK configurado na IDE difere do JDK usado para compilar.

Configuração da IDE (resumo)

VSCode (Extension: Language Support for Java / Java Extension Pack):
- Configure o runtime do projeto (Command Palette -> Java: Configure Java Runtime) e aponte para o mesmo JDK usado na linha de comando.
- Alternativamente, adicione em `settings.json`:

```json
"java.configuration.runtimes": [
	{ "name": "JavaSE-11", "path": "/Library/Java/JavaVirtualMachines/jdk-11.jdk/Contents/Home" }
]
```

IntelliJ IDEA:
- File → Project Structure → Project SDK: selecione o JDK correto.
- File → Settings → Build, Execution, Deployment → Compiler → Java Compiler: ajuste `Target bytecode version` se necessário.

Eclipse:
- Project → Properties → Java Compiler: ajuste `Compiler compliance level` para 1.8 (ou a versão desejada).

O que foi corrigido

- `src/br/com/fiap/produtos/view/CategoriaView.java`: corrigi o `initialSelectionValue` do `JOptionPane.showInputDialog` (antes usava um `int` inválido).
- `src/br/com/fiap/produtos/repository/ProdutoCollectionRepository.java`: usei `ArrayList` em vez de `Vector`, corrigi uso de `toList()` para `collect(Collectors.toList())` (compatibilidade) e declarei a lista como `static final`.
- `src/br/com/fiap/produtos/repository/CategoriaCollectionRepository.java`: troquei `Vector` por `ArrayList` e tornei a lista `static final`.
- `src/br/com/fiap/produtos/App.java`: converti `switch` com `->` para sintaxe clássica `case ...: ... break;` para compatibilidade com Java 8.
- Adicionado `src/br/com/fiap/produtos/TestRunner.java` para testes de repositórios sem GUI.

Próximos passos sugeridos

- Executar manualmente o fluxo na GUI para validar os diálogos Swing.
- Integrar testes automatizados (JUnit) para repositórios.
- Ajustar configurações de build (Maven/Gradle) para facilitar compilação e execução.

Se quiser, eu:
- executo o fluxo GUI passo a passo e relato qualquer problema, ou
- adiciono um `pom.xml` ou `build.gradle` para gerenciar dependências/build.


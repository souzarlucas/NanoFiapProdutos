# Plano de Implementação - Classes Java

## Análise do Estado Atual
Os arquivos já existem mas possuem diferenças significativas em relação ao padrão solicitado. Preciso fazer modificações estruturais importantes.

## Principais Alterações Necessárias

### 1. Categoria.java (model)
**Mudanças necessárias:**
- ❌ Remover campo `descricao` 
- ✅ Adicionar métodos fluentes (setters retornando `this`)
- ✅ Alterar construtor para usar apenas `id` e `nome`
- ✅ Alterar `toString()` para retornar `nome.toUpperCase()`
- ✅ Alterar `equals()` para comparar por `nome` em vez de `id`

### 2. Produto.java (model)
**Mudanças necessárias:**
- ❌ Remover campo `quantidadeEstoque`
- ✅ Adicionar campo `descricao` (String)
- ✅ Alterar campo `categoria` para tipo `Categoria` (não String)
- ✅ Adicionar campo `dataCadastro` (LocalDateTime)
- ✅ Adicionar métodos fluentes
- ✅ Alterar `equals()` para comparar por `nome` e `categoria`

### 3. CategoriaCollectionRepository.java
**Mudanças necessárias:**
- ❌ Trocar `ArrayList` por `Vector`
- ✅ Adicionar dados estáticos pré-cadastrados (3 categorias)
- ✅ Alterar método `save` para retornar `Categoria`
- ❌ Remover métodos `update`, `delete`, `findByNome`
- ✅ Simplificar para apenas: `findAll()`, `findById()`, `save()`

### 4. ProdutoCollectionRepository.java
**Mudanças necessárias:**
- ❌ Trocar `ArrayList` por `Vector`
- ✅ Adicionar método `findByCategoria` com lógica específica
- ❌ Remover métodos extras (`findByFaixaPreco`, `update`, `delete`)
- ✅ Simplificar para apenas: `findAll()`, `findById()`, `findByCategoria()`, `save()`

### 5. Views (OpcaoView, CategoriaView, ProdutoView)
**Mudanças necessárias:**
- ✅ Alterar `OpcaoView` para usar `JOptionPane.showInputDialog` com enum array
- ✅ Alterar `CategoriaView.select()` para usar dropdown com array de categorias
- ✅ Simplificar validações nas views
- ✅ Ajustar lógica para trabalhar com os novos modelos

### 6. App.java
**Mudanças necessárias:**
- ✅ Atualizar para usar os novos métodos dos repositories
- ✅ Ajustar lógica de consulta por categoria
- ✅ Simplificar método de alteração de produto

## Dependências
A ordem de implementação deve seguir as dependências:
1. Model (Categoria, Produto)
2. Repository (dependem dos models)
3. View (dependem dos models e repositories)
4. App (depende de todos)

## Status de Progresso
- [x] 1. Atualizar Categoria.java
- [x] 2. Atualizar Produto.java
- [x] 3. Atualizar CategoriaCollectionRepository.java
- [x] 4. Atualizar ProdutoCollectionRepository.java
- [x] 5. Atualizar Opcao.java
- [x] 6. Atualizar OpcaoView.java
- [x] 7. Atualizar CategoriaView.java
- [x] 8. Atualizar ProdutoView.java
- [x] 9. Atualizar App.java
- [x] 10. Testar compilação

## Resultado Final
✅ **PROJETO IMPLEMENTADO COM SUCESSO!**

Todas as classes foram implementadas conforme especificado:
- **Model**: Categoria e Produto com métodos fluentes
- **Repository**: Classes que simulam banco com Vector e dados pré-cadastrados
- **View**: Interface Swing com diálogos
- **App**: Classe principal com menu interativo

O projeto compila sem erros e está pronto para execução!

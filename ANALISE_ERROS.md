# Análise de Erros - Sistema de Produtos

## Status da Compilação
✅ **O projeto compila sem erros de compilação**

## Problemas Identificados (Runtime/Lógica)

### 1. **Problema no ProdutoView.java - Linha 25-32**
**Issue**: O tratamento de exceção no parsing do preço pode causar loop infinito
```java
BigDecimal preco = null;
do {
    try {
        preco = new BigDecimal(JOptionPane.showInputDialog("Preço"));
    } catch (Exception e) {
        preco = BigDecimal.ZERO;  // ❌ Problema: Se usuário cancelar ou inserir inválido
    }
} while (preco.compareTo(BigDecimal.ZERO) <= 0);  // ❌ Loop infinito se usuário cancelar
```

### 2. **Problema no CategoriaView.java - Linha 12-20**
**Issue**: Não trata adequadamente quando usuário cancela a seleção
```java
public static Categoria select(Categoria categoria) {
    Categoria ret = (Categoria) JOptionPane.showInputDialog(...);
    return ret;  // ❌ Retorna null se usuário cancelar, causando NullPointerException
}
```

### 3. **Problema no App.java - Linha 34**
**Issue**: Potential NullPointerException se usuário cancelar input
```java
String idStr = JOptionPane.showInputDialog("ID do Produto para alterar:");
Long id = Long.parseLong(idStr);  // ❌ NullPointerException se usuário cancelar
```

### 4. **Problema no ProdutoCollectionRepository.java - Método findByCategoria**
**Issue**: Não trata null categories adequadamente
```java
public static List<Produto> findByCategoria(String nomeCategoria) {
    return produtos.stream()
        .filter(p -> p.getCategoria().getNome().equalsIgnoreCase(nomeCategoria))  // ❌ NullPointerException se categoria for null
        .toList();
}
```

## Plano de Correção

### 1. **Corrigir ProdutoView.java**
- Adicionar verificação para usuário cancelando
- Melhorar tratamento de exceções

### 2. **Corrigir CategoriaView.java**
- Adicionar verificação para null return
- Melhorar experiência do usuário

### 3. **Corrigir App.java**
- Adicionar validação para inputs nulos
- Tratar cancelamentos de diálogo

### 4. **Corrigir ProdutoCollectionRepository.java**
- Adicionar proteção contra null categories
- Melhorar robustness

### 5. **Melhorias Gerais**
- Adicionar logging para debugging
- Melhorar validações de entrada
- Adicionar tratamento consistente de erros

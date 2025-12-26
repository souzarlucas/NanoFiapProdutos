# Plano de Correção do Projeto

## Problemas Identificados:

### 1. **Classes Ausentes (Erro de Compilação)**
- Classes do modelo: `Categoria`, `Produto`
- Classes repository: `CategoriaCollectionRepository`, `ProdutoCollectionRepository`
- Classes view: `CategoriaView`, `Opcao`, `OpcaoView`, `ProdutoView`

### 2. **Inconsistências Lógicas**
- Método `System.exit(0)` dentro do switch, mas o loop continua
- Tratamento inconsistente de null no método `CategoriaView.select()`
- Falta de tratamento para listas vazias

### 3. **Estrutura do Código**
- Código funcional mas precisa de melhorias de organização

## Plano de Implementação:

### ✅ Etapa 1: Criar Classes Modelo
- `Categoria.java` - ✅ Criada com métodos completos (getters, setters, equals, hashCode, toString)
- `Produto.java` - ✅ Criada com BigDecimal para preços, getters/setters completos

### ✅ Etapa 2: Criar Classes Repository
- `CategoriaCollectionRepository.java` - ✅ Implementada com métodos CRUD completos
- `ProdutoCollectionRepository.java` - ✅ Implementada com métodos CRUD + consultas por categoria e faixa de preço

### ✅ Etapa 3: Criar Classes View
- `Opcao.java` - ✅ Enum criada com códigos e descrições
- `CategoriaView.java` - ✅ Interface completa para operações de categoria
- `ProdutoView.java` - ✅ Interface completa com validação de preços e quantidade
- `OpcaoView.java` - ✅ Menu principal funcional

### ✅ Etapa 4: Verificação
- Compilação: ✅ Sucesso (todos os .class gerados)
- Execução: ✅ Aplicação inicia corretamente

## CORREÇÕES IMPLEMENTADAS COM SUCESSO!

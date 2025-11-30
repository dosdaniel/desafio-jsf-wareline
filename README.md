# JSF Hello World — Java 8

Projeto mínimo para iniciar com **JSF 2.3 (Java EE 8)** usando **JDK 1.8**.

## Requisitos
- **JDK 1.8**
- **Maven 3.6+**
- Servidor compatível com **Java EE 8** (ex.: **Payara 5** ou **WildFly 18+**).

## Como construir
```bash
mvn clean package
```

Gera: `target/jsf-hello-jsf8.war`

## Como executar
Faça o deploy do `.war` no servidor:
- **Payara** (Admin Console ou `asadmin`)
- **WildFly** (console ou `jboss-cli`)

### Payara Micro (opcional)
Se tiver o `payara-micro.jar`:
```bash
java -jar payara-micro.jar --deploy target/jsf-hello-jsf8.war
```

## Onde editar
- Página: `src/main/webapp/index.xhtml`
- Bean: `src/main/java/br/com/exemplo/helloworld/HelloBean.java`

# Desafio JSF - Crud Produtos - Daniel Oliveira

## Tecnologias utilizadas

- **Java 8 (JDK 1.8)**
- **Java EE 8 / Jakarta EE 8**
- **PrimeFaces 12.0 (Componentes)**
- **WildFly 26.1.3 (Servidor da aplicacão)**
- **H2 Database (Banco de dados em memória)**
- **Maven**

## Funcionalidades

- **CRUD Completo de Produtos:** Listagem, cadastro, edicão e exclusão
- **Persistência:** JPA com H2 (banco em memória, fluxo real de banco de dados)
- **Layout responsivo:** Sidebar fixa em telas Desktop; Menu Drawer em telas mobile
- **UX:** Filtros de pesquisa; Validacões de campos com feedback visual; 
- **Arquitetura do projeto:** Separacão baseada em MVC (`entities`, `repository`, `controller`, `view`)

## Testes
- **Testes básicos com JUnit**

### Pré-requisitos para iniciar o projeto
- **JDK 1.8**
- **Maven 3.6 +**
- **Servidor WildFly 26.x**

---
**Desenvolvido por:** Daniel Oliveira de Sousa
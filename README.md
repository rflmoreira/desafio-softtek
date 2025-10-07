# Desafio Fullstack - Catálogo de Cursos

Este projeto foi desenvolvido como solução para o desafio técnico da Softtek, referente à vaga de **Desenvolvedor Front-end Sênior**, com foco em **Angular**.

---

## 🚀 Como Rodar o Projeto

### 🧩 Pré-requisitos
- Node.js e Angular CLI
- Java 17+ e Maven

### ⚙️ Backend
```bash
cd backend/catalogo-cursos
mvn spring-boot:run
```
A API estará disponível em [http://localhost:8080](http://localhost:8080)

### 💻 Frontend
```bash
cd frontend
npm install
ng serve
```
A aplicação estará disponível em [http://localhost:4200](http://localhost:4200)

---

## 🧠 Decisões Técnicas

- **Reactive Forms:** Implementados para controle detalhado de estado, validações personalizadas e feedback visual.
- **Arquitetura Standalone:** Utilização de componentes standalone (padrão das versões recentes do Angular), reduzindo acoplamento e simplificando dependências.
- **Serviços e Integração:** Comunicação com o backend via `HttpClient`, consumindo endpoints `/courses` (GET e POST).
- **UX e Feedback:** Mensagens de erro, validações reativas e estados de carregamento/sucesso para uma experiência fluida.
- **Organização e Escalabilidade:** Estrutura modular, facilitando manutenção e evolução futura do código.

---

## 🌐 Proxy do Angular

O arquivo `proxy.conf.json` redireciona as requisições de `/courses` para `http://localhost:8080`, simulando um gateway e evitando problemas de **CORS** durante o desenvolvimento.

---

## 🤖 Uso de IA

A Inteligência Artificial teve um papel de **copiloto** ao longo do desenvolvimento, contribuindo para otimizar o tempo e aprimorar a qualidade do código. Suas principais participações incluíram:

- **🚀 Aceleração do Setup e Configuração:**  
  Suporte na criação e configuração dos projetos com *Spring Initializr* e *Angular CLI*, incluindo a implementação do `proxy.conf.json`.

- **⚙️ Geração de Código Boilerplate:**  
  Criação da estrutura inicial de classes (entidades, serviços, componentes), templates HTML para formulários e arquivos de configuração — permitindo que o foco principal permanecesse na lógica de negócio.

- **🧩 Apoio Conceitual e Boas Práticas:**  
  Esclarecimento de conceitos-chave como *Eventos de Domínio*, *Reactive Forms* e a arquitetura *Standalone* do Angular, além de recomendações sobre estilos de documentação e organização do código.

- **🐞 Debugging e Solução de Problemas:**  
  Auxílio na identificação e correção de erros de compilação do TypeScript, conflitos de dependências (*npm*), problemas de importação e falhas em tempo de execução.

- **📝 Documentação:**  
  Sugestões e revisões para comentários no código e na estrutura deste `README.md`.

Em suma, a IA atuou como uma parceira de desenvolvimento, **acelerando tarefas repetitivas e fornecendo insights técnicos**, enquanto **as decisões arquiteturais, a lógica de negócio e a responsabilidade final pelo código** permaneceram integralmente com o desenvolvedor.

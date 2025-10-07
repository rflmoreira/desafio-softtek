# 🧪 Testes

O projeto inclui os **testes unitários mínimos exigidos pelo desafio**, garantindo a qualidade e o comportamento esperado das principais regras de negócio e componentes.  

---

## ⚙️ Backend

Foi implementado um teste unitário para o **CourseService**.  
Este teste valida a lógica de negócio principal, assegurando que a tentativa de criar um curso com dados inválidos  
(ex: `cargaHoraria < 1`) falhe como esperado.

### ▶️ Como Executar os Testes do Backend
```bash
cd backend/catalogo-cursos
mvn test
```

---

## 💻 Frontend

Foi implementado um teste unitário para o **AppComponent** no arquivo `src/app/app.spec.ts`.  
O teste verifica o estado inicial do formulário reativo, confirmando que ele se inicia como **inválido** e, consequentemente,  
que o **botão de submissão está desabilitado**, garantindo o comportamento correto da interface.

Também foi criado um teste básico para o **CourseService** no arquivo `src/app/services/course.spec.ts`,  
garantindo que o serviço é criado corretamente.

### ▶️ Como Executar os Testes do Frontend
```bash
cd frontend
npm test
```

Ou para executar em modo headless (sem interface gráfica):
```bash
npm test -- --watch=false --browsers=ChromeHeadless
```

---

Esses testes asseguram que o fluxo principal da aplicação se mantenha íntegro mesmo após futuras alterações no código.
ЮНИТ-ТЕСТЫ с применением Mock   

Структура:

src/main/java/com/example - исходный тестируемый код  
- исправлена зависимость в классе Lion от Feline
- добавлен специфический класс-наследник класса Lion: LionAlex  
  
src/test/java - юнит-тесты для классов   
- Feline
- Cat
- Lion (2 теста: отдельно параметризованный)
- LionAlex

Jacoco с покрытием классов:

<img width="958" height="214" alt="image" src="https://github.com/user-attachments/assets/264fa20b-3895-4021-b49d-7c111929545d" />

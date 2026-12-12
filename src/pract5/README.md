# Практическая работа № 5

В IntelliJ IDEA откройте нужный класс в `src/pract5` и нажмите зелёный треугольник возле метода `main`.

| Класс для запуска | Что показывает |
| --- | --- |
| `Main` | Удаление дубликатов, линейный поиск, максимум в массиве кругов и в двумерном массиве, расширение массива стека |
| `GenericStackDemo` | Стек `GenericStack<String>` на основе наследования от `ArrayList<String>`. Введите пять строк и увидите их в обратном порядке |
| `MyStackDemo` | Стек `MyStack` на основе наследования от `ArrayList<Object>` и клонирование стека, реализованного через композицию. Введите пять строк |

Стек выдаёт последнюю добавленную строку первой. Например, если по очереди ввести «один», «два», «три», «четыре», «пять», программа выведет сначала «пять», а в конце «один».

`MyStack.clone()` создаёт отдельный объект `ArrayList` для копии стека. Удаление элемента из копии оставляет исходный список прежнего размера. Элементы хранятся по тем же ссылкам. Для строк в примере этого достаточно, потому что строки неизменяемы.

## UML для GenericStack

```mermaid
classDiagram
    class ArrayList~E~
    class InheritedStack["inheritance.GenericStack"]
    class InheritedStack {
        +getSize() int
        +isEmpty() boolean
        +push(E value) void
        +peek() E
        +pop() E
    }
    ArrayList <|-- InheritedStack
```

## UML для MyStack

```mermaid
classDiagram
    class ArrayList~Object~
    class ComposedStack["composition.MyStack"]
    class ComposedStack {
        -ArrayList~Object~ list
        +getSize() int
        +isEmpty() boolean
        +push(Object value) void
        +peek() Object
        +pop() Object
        +clone() MyStack
    }
    class InheritedStack["inheritance.MyStack"]
    class InheritedStack {
        +getSize() int
        +isEmpty() boolean
        +push(Object value) void
        +peek() Object
        +pop() Object
    }
    ComposedStack *-- ArrayList : list
    ArrayList <|-- InheritedStack
```

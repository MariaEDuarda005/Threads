# 📚 README — Programação Concorrente em Java (Threads, Sincronização e Locks)

Este documento apresenta os principais conceitos sobre **programação concorrente em Java**, abordando threads, condições de corrida, sincronização, locks e gerenciamento pelo Sistema Operacional.

---

## 🧵 1. Por que precisamos de Threads?

Um código tradicional executa instruções **de forma sequencial**, ou seja, uma após a outra. Isso significa que ele **não representa paralelismo real**.

Exemplo clássico:
Se duas operações de saque forem executadas “ao mesmo tempo” em uma conta bancária, um código sequencial não simula corretamente esse comportamento paralelo.

Para resolver isso, usamos **threads**, que permitem executar múltiplos fluxos de execução simultaneamente.

---

## 🚀 2. Criando Threads em Java

### ✔ Forma recomendada: Implementando `Runnable`

```java
public class MinhaTarefa implements Runnable {
    @Override
    public void run() {
        System.out.println("Executando tarefa...");
    }
}

Thread t = new Thread(new MinhaTarefa());
t.start();
```

### 🔎 Importante

* Threads Java são **mapeadas diretamente para threads do Sistema Operacional**.
* A ordem de execução **não é previsível**, pois o escalonamento é feito pelo SO.
* Sempre existe uma **thread principal (`main`)** em um programa Java.
* Para garantir sequência entre threads, utilizamos `join()`:

```java
t.join(); // Aguarda a thread terminar
```

---

## ⚠️ 3. Condição de Corrida (Race Condition)

Quando duas ou mais threads acessam o **mesmo recurso compartilhado** simultaneamente e pelo menos uma delas modifica esse recurso, pode ocorrer uma **condição de corrida**.

### 🏦 Exemplo clássico:

Duas threads tentando alterar o saldo da mesma conta bancária ao mesmo tempo → saldo incorreto ou negativo.

---

## 🔐 4. Sincronização com `synchronized`

Para evitar condições de corrida, usamos mecanismos de sincronização.

### 🔒 Bloco sincronizado

```java
public class Contador {
    private int contagem = 0;

    public void incrementar() {
        synchronized (this) {
            contagem++;
        }
        System.out.println("Incrementado com sucesso!");
    }
}
```

### 📌 Como funciona?

* O `synchronized` cria um **monitor (lock intrínseco)**.
* Cada objeto em Java possui um lock interno.
* Apenas **uma thread por vez** pode executar o bloco sincronizado.
* Outras threads aguardam até o lock ser liberado.

### 🧠 Sintaxe geral:

```java
synchronized (objeto) {
    // seção crítica
}
```

A seção crítica é a parte do código que acessa ou modifica um recurso compartilhado.

---

## 🔑 5. Locks Explícitos (`ReentrantLock`)

Além do `synchronized`, podemos usar locks explícitos da biblioteca `java.util.concurrent`.

Eles oferecem **mais controle e flexibilidade**.

### Exemplo com `ReentrantLock`:

```java
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Contador {
    private int contagem = 0;
    private final Lock lock = new ReentrantLock();

    public void incrementar() {
        lock.lock();
        try {
            contagem++;
        } finally {
            lock.unlock();
        }
    }
}
```

### ⚠️ Atenção ao Deadlock

Um **deadlock** ocorre quando duas ou mais threads ficam esperando indefinidamente umas pelas outras liberarem recursos.

Exemplo conceitual:

* Thread A espera recurso da Thread B
* Thread B espera recurso da Thread A
* Nenhuma das duas continua

Use locks com cautela.

---

## 🏗 6. Formas de Criar Threads

### ❌ Estendendo `Thread` (não recomendado)

```java
public class Multiplicador extends Thread {
    public void run() {
        // cálculo demorado
    }
}

Multiplicador m = new Multiplicador();
m.start();
```

### ❗ Problemas dessa abordagem:

* Uso desnecessário de herança
* Quebra boas práticas de OO
* Não separa responsabilidade de tarefa e execução

👉 Prefira implementar `Runnable`.

---

## ⚡ 7. Classes Anônimas e Lambda

Podemos simplificar a criação de threads usando classes anônimas:

```java
Runnable r = new Runnable() {
    public void run() {
        for (int i = 0; i < 10000; i++)
            System.out.println("Programa valor: " + i);
    }
};

Thread t = new Thread(r);
t.start();
```

### ✔ Usando Lambda (mais enxuto):

```java
Runnable r = () -> {
    for (int i = 0; i < 10000; i++) {
        System.out.println("Programa valor: " + i);
    }
};

new Thread(r).start();
```

⚖ **Equilíbrio é importante**:
Código menor ≠ código mais legível. Escolha a abordagem com consciência.

---

## 🖥 8. Como o Sistema Operacional Gerencia Threads

O SO atua como um **gerente**, organizando quais threads usam o processador e por quanto tempo.

### 🧠 Escalonador de Threads

O escalonador decide:

* Quem executa
* Por quanto tempo
* Em qual ordem

### 📌 Exemplo (Round-Robin):

* Thread A → 20ms
* Thread B → 20ms
* Thread C → 20ms
* Repete o ciclo

### 🔄 Algoritmos comuns:

* Round-Robin
* Prioridades
* FIFO (First In, First Out)

---

## 🔄 9. Gerenciamento de Concorrência

Quando múltiplas threads acessam o mesmo recurso:

* Pode haver corrupção de dados
* Pode haver inconsistência
* Pode haver deadlock

Ferramentas importantes:

* `synchronized`
* `Lock`
* Semáforos
* Mutexes
* Monitores

---

## 🎯 Conceitos Fundamentais

| Conceito            | Descrição                                          |
| ------------------- | -------------------------------------------------- |
| Thread              | Fluxo de execução independente                     |
| Concorrência        | Múltiplas tarefas progredindo ao mesmo tempo       |
| Condição de corrida | Acesso simultâneo inseguro a recurso compartilhado |
| Seção crítica       | Parte do código que acessa recurso compartilhado   |
| Lock                | Mecanismo de exclusão mútua                        |
| Deadlock            | Espera infinita entre threads                      |
| Escalonamento       | Organização de execução das threads                |

---

## 📌 Conclusão

Programação concorrente é essencial para:

* Melhorar desempenho
* Utilizar múltiplos núcleos do processador
* Criar aplicações responsivas
* Garantir integridade de dados

Porém, ela exige cuidado.

Sempre que trabalhar com múltiplas threads:

* Identifique recursos compartilhados
* Proteja seções críticas
* Evite deadlocks
* Escolha o mecanismo de sincronização adequado

---

## 📖 Para se aprofundar

Estude:

* Algoritmos de escalonamento
* `java.util.concurrent`
* Semáforos
* Mutex
* Deadlocks
* Programação paralela

Programação concorrente é um dos pilares dos sistemas modernos e um diferencial importante para qualquer desenvolvedor.

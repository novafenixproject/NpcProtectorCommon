# 🔗 NpcProtectorCommon | Camada de Sincronização (O.S.I.N.F.)

> **REPOSITÓRIO PÚBLICO - ORGANIZAÇÃO NOVA FENIX** > **ESCORPO:** COMMON (ESTRUTURA COMPARTILHADA)  
> **STATUS:** CÓDIGO ABERTO APENAS PARA INSPEÇÃO

---

## 📋 Visão Geral
O **NpcProtectorCommon** é a fundação estrutural do sistema O.S.I.N.F. Este módulo atua como um "dicionário compartilhado" entre o Cliente e o Servidor, garantindo que ambos falem a mesma língua durante a execução do mod no servidor **Nova Fenix**.

**Por que este código é público?** Como este módulo faz parte do pacote baixado e executado no cliente, a **Nova Fenix** disponibiliza o código para **auditoria e inspeção**. Isso permite que qualquer usuário verifique a procedência do JAR e confirme que o código é seguro e focado estritamente na sincronização de dados.

## 📂 Convenção de Pacotes (Padrão Rígido)
Estrutura hierárquica oficial da organização:  
`novafenixproject.npcprotector.common.[pacote]`

## 🏗️ Uma "Casca Vazia" por Design
Este módulo é, propositalmente, uma **estrutura sem lógica de decisão**. Ele não armazena algoritmos de cálculo, pesos de IA ou regras de negócio da O.S.I.N.F.

* **Independência:** Este módulo não "conhece" os outros módulos do projeto (Client/Server). Ele define apenas o que é comum a ambos.
* **Inutilidade Isolada:** Sozinho, este módulo não possui funcionalidade. Ele serve apenas como um contrato de interfaces e registros que só ganham vida quando conectados ao módulo `serverside` privado.
* **Segurança:** Nenhum cálculo crítico de jogabilidade é realizado aqui, impedindo que modificações locais no JAR afetem o comportamento do servidor.

---

## 🛠️ O que este módulo contém?
* **Registros Globais:** Definição de IDs de entidades, itens e blocos da O.S.I.N.F.
* **Definição de Redes (Networking):** Estrutura dos pacotes de dados (Payloads) para garantir que o Servidor envie e o Cliente receba as informações corretamente.
* **Componentes de Dados:** Variáveis de estado que precisam ser sincronizadas (ex: status de animação, IDs de alvos).
* **Utilitários Compartilhados:** Funções matemáticas simples e auxiliares de código usadas em ambos os lados.

---

## ⚖️ Licença e Colaboração
* **Licença:** Código aberto estritamente para **inspeção e aprendizado**. Não é permitida a redistribuição ou uso comercial.
* **Desenvolvimento:** Devido à natureza do projeto, **não é possível aceitar colaborações externas** neste módulo. O desenvolvimento do `common` é restrito apenas aos desenvolvedores que possuem acesso ao módulo `serverside`, uma vez que qualquer mudança aqui exige uma alteração imediata na lógica privada do servidor.

---

## 🚀 Como Inspecionar
Se você deseja auditar o código para garantir a segurança da sua instalação:
1.  Clone o repositório. ```git clone```
2.  Navegue até `src/main/java/novafenixproject/npcprotector/common/`.
3.  Todo o código executado na sua máquina está presente aqui, veja que não contém codigo malisioso
4.  É totalmente normal desconfiar da procedência de arquivos desconhecidos, qualquer dúvida entre em contato no servidor do discord.

---

> *"O Common é a ponte; a ponte não decide quem a atravessa, ela apenas garante o caminho."* — **Protocolo de Sincronização Nova Fenix**

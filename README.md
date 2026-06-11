# Sistema de Controle de Estacionamento 🚗🏍️

![Status do Projeto](https://img.shields.io/badge/Status-Conclu%C3%ADdo-brightgreen)
![Paradigma](https://img.shields.io/badge/Paradigma-POO-blue)

Este é um sistema robusto para gerenciamento e controle de fluxo de veículos em um estacionamento. O projeto foi totalmente refatorado para adotar as melhores práticas de Programação Orientada a Objetos (POO), garantindo um código limpo, escalável e de fácil manutenção.

---

## 🛠️ Melhorias e Tecnologias Implementadas

A refatoração teve como foco principal a estabilidade e a arquitetura do software. As principais implementações foram:

* **Herança:** Criação de uma estrutura de classes otimizada (ex: classe abstrata `Veiculo` servindo de base para `Carro`, `Moto`, etc.), evitando a duplicação de código.
* **Enums (Enumerações):** Utilizados para padronizar e controlar de forma segura os status dos veículos, tipos de vagas e tarifas, eliminando o uso de strings soltas ("magic strings").
* **Tratamento de Exceções (Try-Catch):** Implementação de blocos de captura de erros para lidar com entradas inválidas, falta de vagas ou busca por veículos inexistentes, impedindo o fechamento inesperado do sistema.

---

## 🚀 Funcionalidades

* **Entrada de Veículos:** Registro com validação automática de dados e atribuição de vagas por tipo de veículo.
* **Cálculo de Tarifas:** Automatizado com base no tempo de permanência e tipo do veículo (utilizando polimorfismo).
* **Saída de Veículos:** Liberação de vaga e emissão do resumo de pagamento.
* **Logs de Erro:** Sistema protegido contra falhas de digitação do usuário ou dados corrompidos.

---

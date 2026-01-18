# 📱 Hospital Bed Monitor | Android Client

> **Cliente Mobile Moderno para Gestão Hospitalar**
> *Parte da solução Full-Stack desenvolvida para monitoramento de leitos em tempo real.*

Este projeto é um exemplo prático de **Modern Android Development (MAD)**, utilizando as APIs mais recentes do Google (Target SDK 36) e uma arquitetura reativa para consumir a API de Backend Spring Boot.

[![Kotlin](https://img.shields.io/badge/Kotlin-1.9%2B-purple.svg?logo=kotlin)](https://kotlinlang.org)
[![Compose](https://img.shields.io/badge/Jetpack%20Compose-BOM%202026-green.svg?logo=android)](https://developer.android.com/jetpack/compose)
[![Retrofit](https://img.shields.io/badge/Retrofit-3.0.0-square.svg)](https://square.github.io/retrofit/)
[![Status](https://img.shields.io/badge/Build-Passing-success)]()

## 🎯 Visão Geral
O aplicativo atua como interface para a equipe de enfermagem visualizar o status dos leitos (Livre, Ocupado, Manutenção). O foco do projeto é a **Engenharia de Software**, demonstrando:
1.  **Separação de Responsabilidades:** Arquitetura MVVM.
2.  **Gerenciamento de Estado:** UI Declarativa com Jetpack Compose e StateFlow.
3.  **Qualidade de Código:** Testes com MockK e Coroutines Test.

## 🛠 Tech Stack (Bleeding Edge)

O projeto utiliza as dependências mais atuais disponíveis no mercado:

* **Core:** Android SDK 36 (Android 16 Preview)
* **UI:** Jetpack Compose (BOM 2026.01.00) + Material Design 3
* **Arquitetura:** Lifecycle & ViewModel 2.10.0
* **Rede:** Retrofit 3.0.0 + Gson Converter
* **Assincronismo:** Kotlin Coroutines 1.10.2
* **Testes:** MockK 1.14.7, JUnit 4, AndroidX Core Testing

## 🏗 Arquitetura e Estrutura

O projeto segue o padrão **MVVM (Model-View-ViewModel)** com injeção de dependências manual, organizado por camadas funcionais conforme imagem abaixo:

```mermaid
graph TD
    UI[Activity/Screen] -->|Observa| VM[LeitoViewModel]
    VM -->|Solicita Dados| Repo[RetrofitClient]
    Repo -->|JSON| API[Spring Boot API]
    VM -.->|Emite Estado| UIState[LeitoUiState]
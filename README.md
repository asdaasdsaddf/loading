# Meu App - Android APK

Um aplicativo Android simples criado com Kotlin.

## Funcionalidades

- Exibe uma mensagem de boas-vindas
- Botão interativo que conta os cliques

## Como compilar

### Requisitos

- Android Studio (recomendado) ou Android SDK instalado
- Java 8+

### Compilando com Android Studio

1. Abra o projeto no Android Studio
2. Aguarde o Gradle sincronizar
3. Clique em **Build > Build Bundle(s) / APK(s) > Build APK(s)**
4. O APK será gerado em `app/build/outputs/apk/debug/app-debug.apk`

### Compilando pela linha de comando

```bash
# Linux/Mac
./gradlew assembleDebug

# Windows
gradlew.bat assembleDebug
```

O APK de debug será gerado em:
```
app/build/outputs/apk/debug/app-debug.apk
```

## Estrutura do Projeto

```
app/
├── src/main/
│   ├── java/com/example/myapp/
│   │   └── MainActivity.kt       # Activity principal
│   ├── res/
│   │   ├── layout/
│   │   │   └── activity_main.xml # Layout da tela
│   │   └── values/
│   │       ├── strings.xml       # Textos do app
│   │       └── themes.xml        # Tema visual
│   └── AndroidManifest.xml       # Configuração do app
├── build.gradle                  # Dependências do módulo
└── proguard-rules.pro
build.gradle                      # Build raiz
settings.gradle                   # Configuração do projeto
```

## Configurações

- **minSdk**: 24 (Android 7.0+)
- **targetSdk**: 34 (Android 14)
- **Linguagem**: Kotlin

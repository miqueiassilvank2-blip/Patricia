# Patricia 5.1 OEX para Android

APK arm64-v8a do motor UCI Patricia 5.1, de Adam Kulju, para GUIs Android compatíveis com OEX, como DroidFish e Chessis. O app declara `minSdk 24`.

## Gerar o APK

No GitHub, abra **Actions → Build Patricia OEX APK → Run workflow**. Para publicar uma Release, crie e envie uma tag `v*` (por exemplo `v5.1.0`). Sem secrets de assinatura, o workflow usa uma chave de debug Android; para uma chave própria, configure `ANDROID_KEYSTORE_BASE64`, `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS` e `ANDROID_KEY_PASSWORD` nos secrets do repositório.

O APK assinado aparece em **Actions → execução → Artifacts** e, quando acionado por tag, também em **Releases**.

## Instalar e selecionar

Baixe `Patricia-5.1-OEX.apk` em Artifacts ou Releases e instale no Android. No DroidFish ou Chessis, abra a seleção/configuração de engine, atualize ou importe os motores OEX e escolha **Patricia 5.1**.

## Licença e créditos

Patricia é © Adam Kulju e distribuída sob a licença MIT; o arquivo completo está em [`LICENSE-Patricia`](LICENSE-Patricia). Créditos do motor: Adam Kulju, https://github.com/Adam-Kulju/Patricia. O suporte OEX segue o projeto de Gerhard Kalab: https://github.com/gkalab/chessenginesupport-androidlib.

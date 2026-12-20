# Twerk Shamer

Клиентский мод для Minecraft 1.8.9 на Ornithe (Fabric).

Если игрок поворачивается к вам спиной и быстро приседает (4+ раза в секунду), над его головой
появляются стрелка и надпись «ДАЛБАЕБ» (видно сквозь стены), а также играет сирена.
Чем ближе игрок, тем громче сирена.

## Настройки

Все значения в `src/main/java/dev/twerkshamer/Config.java`: порог приседаний, дистанция, громкость, текст.

## Сборка

```
./gradlew build
```

Готовый jar лежит в `build/libs/` (файл без `-sources`). Нужна JDK 17 (Gradle 7.5.1 не поддерживает более новые).

## Заметки

- Версии `minecraft_version`, `feather_mappings` и `loader_version` в `gradle.properties` проверьте на https://ornithemc.net/develop.
- Сирена генерируется кодом и играет через Java Sound, поэтому ползунок громкости Minecraft на неё не влияет (`SIREN_VOLUME` в Config).

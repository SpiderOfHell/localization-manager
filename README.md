# Проект создан для Ubuntu на ядре Linux и запускается посредством Docker desktop

## Как меня загрузить или за что мне всё это

1. Скачайте wsl, если вы являетесь свидетелем Windows на ПК, откройте терминал (cmd) от имени администратора и введите:

`wsl --install -d Ubuntu`
    * перезагрузите устройство и заново откройте терминал

2. Запустите wsl и следуйте инструкциям Ubuntu. Пароль не отображается при вводе.

`wsl`

3. Скачайте [Docker desktop](https://docs.docker.com/desktop/setup/install/windows-install/), запустите его

4. Включите интеграцию wsl с docker:
    * Откройте Docker Desktop в Windows и нажмите на иконку шестерёнки (Settings) в правом верхнем углу
    * Перейдите во вкладку Resources, WSL Integration
    * Включите галочку Enable integration with my default WSL distro и переведите тумблер напротив вашей Ubuntu в положение On
    * Нажмите Apply & restart и перезапустите терминал Ubuntu

5. Следуйте инструкциям по настройке среды Linux в терминале. Создайте папку, можно по пути home/<имя пользователя>/

```
cd ~
mkdir projects
cd projects
```

6. Обновите и скачайте все возможные обновления Ubuntu и скачайте Java

`sudo apt update && sudo apt install -y default-jdk`

7. Введите следующую команду, если в выводе будет версия, то пропустите шаг 8

`git --version`

8. Скачайте Git в ваш Ubuntu

`sudo apt install -y git`

9. Скопируйте репозиторий в открытую папку

`git clone https://github.com/SpiderOfHell/localization-manager.git`

10. Зайдите внутрь папки

`cd localization-manager`

11. В терминале wsl напишите 

`docker compose up --build`

12. Дождитесь сборки контейнера и откройте сайт [http://localhost:8080/projects](http://localhost:8080/projects)

13. Логины и пароль показаны на окне авторизации, выберите логин, который вам ближе и войдите в аккаунт. Проект полностью запущен.
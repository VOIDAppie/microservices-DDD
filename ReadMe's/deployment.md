## Implementatie deployment
we hebben ervoor gekozen om op 1 VM alle applicaties te runnen, de reden hiervoor is om de complexiteit te verminderen, we praten hier over de vertical upscaling van de VM,
omdat de VM wel geupgrade moest worden om alle apps te laten draaien.
## problemen
### ssh keys
we hebben een aantal problemen gekregen bij het deployen van de VM, de eerste fout was bijvoorbeeld dat alleen Alperen de VM kon accessen omdat hij bij de configuratie zijn ssh key erin had gezet, we kwamen er dan ook gauw achter om in de map "authorized_keys" binnen de VM ook ieder zn ssh keys erin te zetten, nadat we dit hadden gedaan werkte de VM voor iedereen.
### ports
toen we onze jars in de VM hadden gezet konden we geen communicatie met elkaar hebben we hebben dit opgelost door eem inbound rule toe te voegen voor elk port die door onze applicaties gebruikt wordt in Azure Portal.
### automatisering opstart jars
we hebben heel wat tijd gestopt in het automatiseren van onze opstart sequence, we wilden hierbij dat als de VM opstart de Jars ook automatisch opstarten, we hebben hierbij systemd gebruikt waarbij de we in de system folder van de VM een service file toevoegden en deze service file zou dan een bash file aanroepen die de run commands bevat van de jars. helaas hebben we dit niet werkend gekregen.
## gelukte automatisering
dit is de [bron](https://www.digitalocean.com/community/questions/how-to-start-docker-containers-automatically-after-a-reboot)<br>
het is ons wel gelukt om de docker opstart process te automatisering bij het opstarten, om dit te doen hebben we het volgende gedaan:<br>
`docker update --restart unless-stopped container_id`
<br>
Daarna gingen we kijken of de configuratie correct was van de VM, waaronder dat je alleen met je ssh hoeft in te loggen zonder een wachtwoord mee te geven: <br>
`sudo nano /etc/ssh/sshd_config` in dit file gingen we zoeken naar deze parameter:  <br >
`PubkeyAuthentication yes` <br>
`PasswordAuthentication no`
<br> daarna gingen we alle permissions regelen: <br>

UITLEG WAT ELK COMMAND HIER DOET:
`sudo chmod 600 /home/onstage/.ssh/authorized_keys`
`ch600 `geeft de permissions om voor de authorized_keys mapje read en write rechten te geven
`600` is een setting waarbij:
6= read +write rechten voor de beheerder
0= geen rechten voor de groep en anderen
--------------------------------------------------
`sudo chown onstage:onstage /home/onstage/.ssh/authorized_keys`
`chown` veranderd de ownership van de file
`onstage:onstage` betekend dat de onstage user staat genoteerd als de owner en de groep tegelijk
dit zorgt ervoor dat alleen de onstage user volledige rechten heeft om de contents van de authorized_keys folder te alteren.
-------------------------------------------------
`sudo chmod 700 /home/onstage/.ssh`
chmod 700 zorgt ervoor dat alleen de onstage user toegang heeft tot de authorized_keys folder
700 betekent:
7 = read, write, execute
0 = no permissions voor de groep en anderen aka randoms
execute betekent in dit geval dat de onstage user binnen die folder de files can accessen
---------------------------------------------
chown wordt weer herhaald, precies hetzelfde......
# Opdracht Casus

### Stages goedkeuren-proces
Het goedkeuringsproces is nogal een interessant dingetje. 
* Eerst doet de student een voorstel, dan keurt een commissielid dat goed (of niet natuurlijk). Vervolgens moet een goedgekeurd voorstel door de student, de opdrachtgever en het commissielid ondertekent worden. Hoe zou dat ondertekeningsproces het best ondersteund kunnen worden? (dit is best een technisch rabbit-hole, dus bedenk goed hoe diep je wil gaan)
* Soms wordt tijdens de vacancy een eerder goedkeuringsproces onder de loep genomen (omdat er toch iets mis is gegaan). Dan moet duidelijk aangegeven kunnen worden waar in het proces het probleem zit.

### Uitwerking
Ik heb best lang moeten nadenken hoe ik uiteindelijk dit wilde uitwerken, ik heb alleen wel hierdoor 2.5 dagen aan gewerkt 
ipv 8 uur om de use-case uberhaubt werkend te krijgen. het is wel zo dat de getlogs niet werkt, hij geeft namelijk een lege string.
ipv 8 uur om de use-case uberhaubt werkend te krijgen. het is wel zo dat de getlogs niet werkt, hij geeft namelijk een lege string.ik heb er ook bewust voor gekozen om meerdere repos te maken aangezien dit ervoor zorgt dat het makkelijker is om uit te breiden naarmate de project groter zal worden. en zo zorg je ook voor de seperation of concerns.

### waar ik het meeste aandacht aan heb besteed
Dit is toch wel de voorstel doen en dan de goedkeuring en ondertekeningsproces
, ik heb een poging gedaan aan de 2e gedeelte en heb een logging methode geschreven in de proposalService klasse. ik heb helaas niet genoeg tijd gekregen om dit ook helemaal uit te werken. daarnaast heb ik wel een poging gedaan om een verhalende test klasse te schrijven in de map internship_approvement_process, hier doorloop ik eigenlijk alle stappen die moeten worden gezet die beschreven staan in de casus
### waar ik het minste tijd aan heb besteed
dit is wel de audit logging, zoals ik in de vorige paragraaf heb aangegeven had ik niet genoeg tijd voor de 2e gedeelte van mijn use case, hierdoor heb ik niet kunnen testen of mijn code voor het loggen ook daadwerkelijk werkt. EDIT: na een avondje doorwerken is het toch werkend gekregen.
### wat heb ik kunnen verbeteren
wat ik onmiddelijk al zag is dat mijn applicatie niet stateless is, elk iemand moet de voorstel ondertekenen in een vaste volgorde voordat deze gesubmit kan worden. dit zorgt voor een niet fijne handeling.
daarnaast had ik beter moeten nadenken over hoe de domeinklassen met elkaar samenwerken, dit heeft mij ook veel tijd gekost om ook op te starten.


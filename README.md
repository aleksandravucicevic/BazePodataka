# OLIMP - Informacioni sistem za Olimpijske igre
**OLIMP** je informacioni sistem namijenjen upravljanju podacima vezanim za Olimpijske igre, uključujući sportove, 
discipline, takmičenja, učesnike, kao i njihove prijave i nastupe na takmičenjima. 
Cilj sistema je da omogući efikasno praćenje, organizaciju i analizu podataka o prijavama i nastupima sportista na takmičenjima.


## Funkcionalnosti
Sistem omogućava:
* pregled, pretragu, unos, ažuriranje i brisanje informacija o svim relevantnim entitetima;
* vođenje evidencije o Olimpijskim igrama, sportovima, disciplinama, takmičenjima i fazama takmičenja;
* registraciju i praćenje postignuća individualnih učesnika;
* praćenje prijava na takmičenja i rezultata u pojedinim fazama takmičenja;
* prikaz broja osvojenih medalja po nacionalnim komitetima.


## Glavni entiteti
* Olimpijski komiteti
  * Obuhvataju Međunarodni olimpijski komitet (skraćeno MOK) i Nacionalne olimpijske komitete (skraćeno NOK).
  * MOK ima najveći nivo ovlaštenja u sistemu i predstavlja upravno tijelo.
  * Za svaki komitet se čuva informacija o jedinstvenom identifikatoru, kao i naziv komiteta.
 
* Učesnici/Sportisti
  * Za svakog sportistu se u bazi podataka čuva informacija o jedinstvenom identifikatoru, imenu, prezimenu, datumu rođenja i polu sportiste.
  * Sportisti uglavnom nastupaju na Olimpijskim igrama predstavljajući svoj nacionalni komitet, dok u posebnim slučajevima mogu da nastupaju kao individualni neutralni sportisti.
  * Trenutna verzija aplikacije podržava rad samo sa individualnim sportistima.

* Sport i disciplina
  * Za sport se čuvaju identifikator i naziv, a disciplina pripada određenom sportu i ima svoj naziv.
  * Takmičenja se organizuju po disciplinama u okviru sportova.
 
* Takmičenje
  * Povezuje sport, disciplinu i konkretne Olimpijske igre.
  * Kategorizovano je po polu (muško, žensko i mješovito), kao i po tipu (individualno, u paru i timsko).
  * Trenutna verzija aplikacije podržava isključivo rad sa individualnim nastupima takmičara na takmičenjima.
 
* Runda
  * Predstavlja fazu takmičenja (npr. kvalifikaciona, grupna, eliminaciona, repasaž, finale, borba za bronzu).
  * Čuva informaciju o fazi takmičenja i rednom broju runde.
 
* Prijava
  * Bilježi koji sportista je prijavljen na koje takmičenje i datum prijave.
  * Sportista se može prijaviti na takmičenja iz više disciplina istog ili različitih sportova.
 
* Takmičarski nastup
  * Čuva informacije o rezultatu, plasmanu i osvojenoj medalji.
  * U trenutnoj verziji aplikacije podržan je isključivo rad sa pojedinačnim nastupima takmičara na takmičenjima bez međusobnih duela.
  * Nastup u finalu i nastup za bronzu (na istom takmičenju) su međusobno isključivi za posmatranog takmičara.

 
## Izvještavanje
Sistem omogućava pregled broja osvojenih medalja po olimpijskim komitetima, pri čemu su medalje klasifikovane po vrstama (zlato, srebro, bronza), 
a komiteti sortirani po ukupnom broju osvojenih medalja.


## Mogućnost proširenja
Postoji mogućnost proširenja funkcionalnosti sistema na sljedeće načine:
* podrška za timove kao učesnike;
* podrška za timska i mješovita takmičenja;
* nadogradnja vođenja evidencije o nastupima u fazama u okviru jednog takmičenja;
* proširen sistem statistike i prikaza rezultata.


## Tehnologije
Primijenjeni alati i tehnologije:
* Java / Java Swing - poslovna logika i grafički korisnički interfejs
* MySQL / JDBC - baza podataka i upravljanje entitetima
* Eclipse / MySQL Workbench - okruženja za razvoj


# Autorska prava
© 2025 Aleksandra Vučićević. Sva prava zadržana.

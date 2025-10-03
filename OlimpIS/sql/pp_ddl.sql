-- prijava - sportista
create view view_individualne_prijave as
select p.IdTakmicenja, p.IdUcesnika, p.DatumPrijave,
oi.IdOlimpijskihIgara, oi.Godina, oi.Sezona, oi.Tip as TipIgara, oi.DrzavaDomacin, oi.Otvaranje, oi.Zatvaranje, 
s.IdSporta, s.Naziv as NazivSporta, d.Naziv as NazivDiscipline,
t.Pol as TakmicenjePol, t.Tip as TipTakmicenja, 
sp.Ime, sp.Prezime, sp.DatumRodjenja, sp.Pol as PolSportiste,
ok.IdKomiteta, ok.Tip as TipKomiteta, ok.ImeZaPrikaz
from prijava p 
inner join takmicenje t on t.IdTakmicenja=p.IdTakmicenja 
inner join olimpijskeigre OI on OI.IdOlimpijskihIgara=t.IdOlimpijskihIgara
inner join disciplina d on d.IdSporta=t.IdSporta and d.Naziv=t.NazivDiscipline
inner join sport s on s.IdSporta=d.IdSporta 
inner join sportista sp on sp.IdUcesnika=p.IdUcesnika 
inner join ucesnik u on u.IdUcesnika=p.IdUcesnika 
inner join olimpijskikomitet ok on ok.IdKomiteta=u.IdKomiteta;

-- takmicarski nastup
create view view_takmicarski_nastup_detaljno as
select tn.IdNastupa, 
r.RedniBroj, r.IdTakmicenja, r.Faza,
oi.IdOlimpijskihIgara, oi.Godina, oi.Sezona, oi.Tip, oi.DrzavaDomacin, oi.Otvaranje, oi.Zatvaranje,
s.IdSporta, s.Naziv as SportNaziv, d.Naziv as DisciplinaNaziv,
t.Pol as TakmicenjePol, t.Tip as TipTakmicenja,
p.IdUcesnika, p.DatumPrijave,
sp.Ime, sp.Prezime, sp.DatumRodjenja, sp.Pol as SportistaPol, 
ok.IdKomiteta, ok.Tip TipOK, ok.ImeZaPrikaz, 
tn.Vrsta, tn.`Status`, tn.Skor, tn.TipSkora, tn.Plasman, tn.Medalja
from takmicarskinastup tn
inner join prijava p on p.IdTakmicenja=tn.IdTakmicenja and p.IdUcesnika=tn.IdUcesnika
inner join runda r on r.RedniBroj=tn.RedniBrojRunde and r.IdTakmicenja=tn.IdTakmicenja and r.Faza=tn.Faza
inner join takmicenje t on t.IdTakmicenja=tn.IdTakmicenja
inner join olimpijskeigre oi on oi.IdOlimpijskihIgara=t.IdOlimpijskihIgara
inner join (
	disciplina d inner join sport s on s.IdSporta=d.IdSporta )
    on d.IdSporta=t.IdSporta and d.Naziv=t.NazivDiscipline
inner join (
	ucesnik u inner join sportista sp on sp.IdUcesnika=u.IdUcesnika
    ) on u.IdUcesnika=p.IdUcesnika
inner join olimpijskikomitet ok on ok.IdKomiteta=u.IdKomiteta;

create view medalje_po_komitetu as
select ok.ImeZaPrikaz as Komitet,
sum(case when tn.Medalja='zlatna' then 1 else 0 end) as Zlatne,
sum(case when tn.Medalja='srebrna' then 1 else 0 end) as Srebrne,
sum(case when tn.Medalja='bronzana' then 1 else 0 end) as Bronzane,
count(*) as Ukupno
from olimpijskikomitet as ok
inner join ucesnik u on ok.IdKomiteta=u.IdKomiteta
inner join takmicarskinastup tn on tn.IdUcesnika=u.IdUcesnika
where tn.Medalja is not null and tn.Medalja<>'bez medalje'
group by ok.IdKomiteta
order by Ukupno desc, Zlatne desc, Srebrne desc, Bronzane desc;


delimiter $$
create procedure dodaj_nastup(in pIdTakmicenja int, in pIdUcesnika int, in pRedniBrojRunde int, in pFaza varchar(20), in pVrsta varchar(20), in pStatus varchar(20), in pSkor varchar(30), in pTipSkora varchar(30), in pPlasman int, in pMedalja varchar(30))
begin
	declare takmicenje_valid int;
    declare runda_valid int;
    declare vMedalja varchar(30);
    declare vPlasman int;
    
    -- validacija enum tipova
    -- faza
    if pFaza not in ('kvalifikaciona', 'grupna', 'eliminaciona', 'finalna', 'za bronzu', 'repasaz', 'egzibiciona')
    then
		signal sqlstate '45000'
        set message_text = 'Neispravna vrednost za fazu';
	end if;
    
    -- vrsta
     if pVrsta not in ('pojedinacni', 'duel')
    then
		signal sqlstate '45000'
        set message_text = 'Neispravna vrednost za vrstu nastupa';
	end if;
    
    -- status
    if pStatus not in ('zakazan','odigran','otkazan')
    then
		signal sqlstate '45000'
        set message_text = 'Neispravna vrednost za status';
	end if;
    
    -- tipskora
    if pTipSkora not in ('vrijeme', 'udaljenost', 'poeni', 'rezultat meca', 'tezina', 'broj udaraca', 'rang', 'kombinovani', 'drugo')
    then
		signal sqlstate '45000'
        set message_text = 'Neispravna vrednost za tip skora';
	end if;
    
    -- medalja
    if pMedalja is not null and pMedalja not in ('zlatna','srebrna','bronzana','bez medalje')
    then
		signal sqlstate '45000'
        set message_text = 'Neispravna vrednost za medalju';
	end if;
    
    -- provjera postojanja runde
    set runda_valid = (
		select count(*)
        from runda
        where IdTakmicenja=pIdTakmicenja and RedniBroj=pRedniBrojRunde and Faza=pFaza
	);
    
    if runda_valid = 0 
    then
		signal sqlstate '45000'
        set message_text = 'Runda sa datim brojem i fazom ne postoji za dato takmicenje!';
	end if;
    
    -- provjera da li je ucesnik prijavljen na odgovarajuce takmicenje
    set takmicenje_valid = (
		select count(*) from prijava
        where IdTakmicenja=pIdTakmicenja and IdUcesnika=pIdUcesnika
	);
	
    if takmicenje_valid = 0
    then
		signal sqlstate '45000'
        set message_text = 'Ucesnik nije prijavljen na posmatrano takmicenje';
	end if;
    
    
    -- provjera mogucnosti takmicenja takmicara u konretnoj fazi/rundi takmicenja
    if pFaza in ('finalna', 'za bronzu')
    then
		if exists (
			select 1
            from takmicarskinastup 
            where IdTakmicenja=pIdTakmicenja and IdUcesnika=pIdUcesnika and Faza in ('finalna', 'za bronzu'))
        then
			signal sqlstate '45000'
            set message_text='Učesnik već ima nastup u ovoj fazi.';
		end if;
        
	elseif pFaza in ('eliminaciona', 'repasaz', 'kvalifikaciona')
    then
		if exists (
			select 1
            from takmicarskinastup
            where IdTakmicenja=pIdTakmicenja and IdUcesnika=pIdUcesnika and Faza=pFaza and RedniBrojRunde=pRedniBrojRunde)
		then
			signal sqlstate '45000'
            set message_text='Učesnik već ima nastup u ovoj rundi eliminacione faze';
		end if;
	end if;
    
    
    -- validacija konzistentnosti statusa, plasmana i medalja u pojedinim fazama takmicenja
    if pStatus in ('zakazan', 'otkazan')
    then
		if pPlasman is not null or pMedalja is not null
        then
			-- signal sqlstate '45000'
            -- set message_text='Za zakazan/otkazan nastup, takmičari ne mogu imati plasman i medalju';
            set vPlasman=null;
			set vMedalja=null;
		end if;
	
    elseif pStatus='odigran'
    then
		if pFaza='finalna'
		then
			if pPlasman is null
			then
				signal sqlstate '45000'
				set message_text='Nedostaje plasman';
			end if;
        
			if pPlasman not in (1,2)
			then
				signal sqlstate '45000'
				set message_text='U finalnoj fazi, plasman takmičara može biti samo 1 ili 2';
			end if;
				
			if (pPlasman=1 and pMedalja<>'zlatna') or (pPlasman=2 and pMedalja<>'srebrna')
			then
				signal sqlstate '45000'
				set message_text='Medalja nije u skladu sa plasmanom u finalnoj fazi takmičenja';
			end if;
			
            set vPlasman=pPlasman;
            set vMedalja=pMedalja;
		
        elseif pFaza='za bronzu'
		then
			if pPlasman is null
			then
				signal sqlstate '45000'
				set message_text='Nedostaje plasman';
			end if;
            
			if pPlasman not in (3,4)
			then
				signal sqlstate '45000'
				set message_text='U nastupu za bronzu, plasman mora biti 3 ili 4';
			end if;
        
			if (pPlasman=3 and pMedalja<>'bronzana') or (pPlasman=4 and pMedalja<>'bez medalje')
            then
				signal sqlstate '45000'
                set message_text='Medalja nije u skladu sa plasmanom u nastupu za bronzu';
			end if;
            
            set vPlasman=pPlasman;
            set vMedalja=pMedalja;
            
		else
			set vPlasman=pPlasman;
			set vMedalja=null;
		end if;
	end if;
    
    insert into takmicarskinastup(RedniBrojRunde, IdTakmicenja, Faza, IdUcesnika, Vrsta, `Status`, Skor, TipSkora, Plasman, Medalja)
    values(pRedniBrojRunde, pIdTakmicenja, pFaza, pIdUcesnika, 'pojedinacni' , pStatus, pSkor, pTipSkora, pPlasman, vMedalja);
end$$
delimiter ;


delimiter $$
create procedure azuriraj_nastup(in pIdNastupa int, in pIdTakmicenja int, in pIdUcesnika int, in pRedniBrojRunde int, in pFaza varchar(20), in pVrsta varchar(20), in pStatus varchar(20), in pSkor varchar(30), in pTipSkora varchar(30), in pPlasman int, in pMedalja varchar(30))
begin
	declare vCount int;
    declare takmicenje_valid int;
    declare runda_valid int;
    declare vMedalja varchar(30);
    declare vPlasman int;
    
     -- validacija enum tipova
    -- faza
    if pFaza not in ('kvalifikaciona', 'grupna', 'eliminaciona', 'finalna', 'za bronzu', 'repasaz', 'egzibiciona')
    then
		signal sqlstate '45000'
        set message_text = 'Neispravna vrednost za fazu';
	end if;
    
    -- vrsta
     if pVrsta not in ('pojedinacni', 'duel')
    then
		signal sqlstate '45000'
        set message_text = 'Neispravna vrednost za vrstu nastupa';
	end if;
    
    -- status
    if pStatus not in ('zakazan','odigran','otkazan')
    then
		signal sqlstate '45000'
        set message_text = 'Neispravna vrednost za status';
	end if;
    
    -- tipskora
    if pTipSkora not in ('vrijeme', 'udaljenost', 'poeni', 'rezultat meca', 'tezina', 'broj udaraca', 'rang', 'kombinovani', 'drugo')
    then
		signal sqlstate '45000'
        set message_text = 'Neispravna vrednost za tip skora';
	end if;
    
    -- medalja
    if pMedalja is not null and pMedalja not in ('zlatna','srebrna','bronzana','bez medalje')
    then
		signal sqlstate '45000'
        set message_text = 'Neispravna vrednost za medalju';
	end if;
    
    -- provjera postojanja nastupa
    set vCount = (
		select count(*)
        from takmicarskinastup
        where IdNastupa=pIdNastupa
	);
    
    if vCount = 0
    then
		signal sqlstate '45000'
        set message_text='Takmičarski nastup ne postoji za zadate vrednosti';
	end if;
    
    -- provjera postojanja runde
    set runda_valid = (
		select count(*)
        from runda
        where IdTakmicenja=pIdTakmicenja and RedniBroj=pRedniBrojRunde and Faza=pFaza
	);
    
    if runda_valid = 0 
    then
		signal sqlstate '45000'
        set message_text = 'Runda sa datim brojem i fazom ne postoji za dato takmicenje!';
	end if;
    
    -- provjera da li je ucesnik prijavljen na odgovarajuce takmicenje
    set takmicenje_valid = (
		select count(*) from prijava
        where IdTakmicenja=pIdTakmicenja and IdUcesnika=pIdUcesnika
	);
	
    if takmicenje_valid = 0
    then
		signal sqlstate '45000'
        set message_text = 'Ucesnik nije prijavljen na posmatrano takmicenje';
	end if;
    
    
    -- provjera mogucnosti takmicenja takmicara u konretnoj fazi/rundi takmicenja
    if pFaza in ('finalna', 'za bronzu')
    then
		if exists (
			select 1
            from takmicarskinastup 
            where IdTakmicenja=pIdTakmicenja and IdUcesnika=pIdUcesnika and Faza in ('finalna', 'za bronzu') and IdNastupa<>pIdNastupa)
        then
			signal sqlstate '45000'
            set message_text='Učesnik već ima nastup u ovoj fazi.';
		end if;
        
	elseif pFaza in ('eliminaciona', 'repasaz', 'kvalifikaciona')
    then
		if exists (
			select 1
            from takmicarskinastup
            where IdTakmicenja=pIdTakmicenja and IdUcesnika=pIdUcesnika and Faza=pFaza and RedniBrojRunde=pRedniBrojRunde and IdNastupa<>pIdNastupa)
		then
			signal sqlstate '45000'
            set message_text='Učesnik već ima nastup u ovoj rundi eliminacione faze';
		end if;
	end if;
    
    -- validacija konzistentnosti statusa, plasmana i medalja u pojedinim fazama takmicenja
    if pStatus in ('zakazan', 'otkazan')
    then
		if pPlasman is not null or pMedalja is not null
        then
			-- signal sqlstate '45000'
            -- set message_text='Za zakazan/otkazan nastup, takmičari ne mogu imati plasman i medalju';
            set vPlasman=null;
			set vMedalja=null;
		end if;
	
    elseif pStatus='odigran'
    then
		if pFaza='finalna'
		then
			if pPlasman is null
			then
				signal sqlstate '45000'
				set message_text='Nedostaje plasman';
			end if;
        
			if pPlasman not in (1,2)
			then
				signal sqlstate '45000'
				set message_text='U finalnoj fazi, plasman takmičara može biti samo 1 ili 2';
			end if;
				
			if (pPlasman=1 and pMedalja<>'zlatna') or (pPlasman=2 and pMedalja<>'srebrna')
			then
				signal sqlstate '45000'
				set message_text='Medalja nije u skladu sa plasmanom u finalnoj fazi takmičenja';
			end if;
			
            set vPlasman=pPlasman;
            set vMedalja=pMedalja;
		
        elseif pFaza='za bronzu'
		then
			if pPlasman is null
			then
				signal sqlstate '45000'
				set message_text='Nedostaje plasman';
			end if;
            
			if pPlasman not in (3,4)
			then
				signal sqlstate '45000'
				set message_text='U nastupu za bronzu, plasman mora biti 3 ili 4';
			end if;
        
			if (pPlasman=3 and pMedalja<>'bronzana') or (pPlasman=4 and pMedalja<>'bez medalje')
            then
				signal sqlstate '45000'
                set message_text='Medalja nije u skladu sa plasmanom u nastupu za bronzu';
			end if;
            
            set vPlasman=pPlasman;
            set vMedalja=pMedalja;
            
		else
			set vPlasman=pPlasman;
			set vMedalja=null;
		end if;
	end if;
    
    update takmicarskinastup
    set `Status`=pStatus,
		Skor=pSkor,
        TipSkora=pTipSkora,
        Plasman=vPlasman,
        Medalja=vMedalja
	where IdNastupa=pIdNastupa;
    
end$$
delimiter ;
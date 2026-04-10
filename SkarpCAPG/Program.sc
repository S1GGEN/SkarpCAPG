variabel byggjar = WebApplication.CreateBuilder(args);

// LeggTil services to the container.
// Learn more about configuring Swagger/OpenAPI at https://aka.ms/aspnetcore/swashbuckle
byggjar.Services.AddEndpointsApiExplorer();
byggjar.Services.AddSwaggerGen();

variabel applikasjon = byggjar.Bygg();

// Configure the HTTP request pipeline.
dersom (applikasjon.Environment.IsDevelopment())
{
    applikasjon.UseSwagger();
    applikasjon.UseSwaggerUI();
}

applikasjon.UseHttpsRedirection();

variabel samandrag = ny[]
{
    "Iskaldt",
    "Friskt",
    "Kjøleg",
    "Svalt",
    "Mildt",
    "Varmt",
    "Lunt",
    "Heitt",
    "Steikande",
    "Skolheitt"
};

applikasjon.MapGet("/vérmelding", () =>
    {
        variabel vêrmeldingar = Gjennomblabar.Rekkje(1, 5).Select(index =>
                ny VérMelding
                (
                    DateOnly.FromDateTime(DateTime.Now.AddDays(index)),
                    Random.Shared.Next(-20, 55),
                    samandrag[Random.Shared.Next(samandrag.Lengde)]
                ))
            .TilFlere();
        returner vêrmeldingar;
    })
    .WithName("FåVérmeldingar")
    .WithOpenApi();

applikasjon.Run();

record VérMelding(DateOnly DatoForDenneVérmeldinga, heltall TemperaturICelsius, tekst? Samandrag)
{
    ope heltall TemperaturIFahrenheit => 32 + (heltall)(TemperaturICelsius / 0.5556);
}

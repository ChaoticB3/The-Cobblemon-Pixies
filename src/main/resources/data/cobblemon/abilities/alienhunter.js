{
    onAnySwitchIn(pokemon) {
        if (!pokemon?.hp);
        const id = pokemon.species.id;
        if (
            id !== "deoxys" &&
            id !== "deoxysattack" &&
            id !== "deoxysdefense" &&
            id !== "deoxysspeed" &&
            id !== "rayquaza"
        ) return;
        const holder = this.effectState.target;
        this.add("-activate", holder, "ability: Alien Hunter");
        this.boost({atk: 1,spa: 1,spd: 2, def: 2}, holder, holder);
    },
    flags: {},
    name: "AlienHunter",
    rating: 5
}

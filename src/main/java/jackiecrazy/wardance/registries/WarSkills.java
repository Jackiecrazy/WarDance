package jackiecrazy.wardance.registries;

import jackiecrazy.wardance.WarDance;
import jackiecrazy.wardance.skill.Skill;
import jackiecrazy.wardance.skill.SkillColors;
import jackiecrazy.wardance.skill.bursts.*;
import jackiecrazy.wardance.skill.coupdegrace.BiteTheDust;
import jackiecrazy.wardance.skill.coupdegrace.CoupDeGrace;
import jackiecrazy.wardance.skill.coupdegrace.ShieldCrush;
import jackiecrazy.wardance.skill.crownchampion.CrownChampion;
import jackiecrazy.wardance.skill.descend.PhantomDive;
import jackiecrazy.wardance.skill.feint.Feint;
import jackiecrazy.wardance.skill.feint.Taunt;
import jackiecrazy.wardance.skill.fiveelementfist.*;
import jackiecrazy.wardance.skill.grapple.*;
import jackiecrazy.wardance.skill.heavyblow.HeavyBlow;
import jackiecrazy.wardance.skill.heavyblow.Momentum;
import jackiecrazy.wardance.skill.heavyblow.Silencer;
import jackiecrazy.wardance.skill.heavyblow.Stagger;
import jackiecrazy.wardance.skill.hex.Hex;
import jackiecrazy.wardance.skill.hex.ItchyCurse;
import jackiecrazy.wardance.skill.hex.Petrify;
import jackiecrazy.wardance.skill.ironguard.*;
import jackiecrazy.wardance.skill.judgment.ViralDecay;
import jackiecrazy.wardance.skill.kick.*;
import jackiecrazy.wardance.skill.mementomori.*;
import jackiecrazy.wardance.skill.misc.*;
import jackiecrazy.wardance.skill.projectile.Countershot;
import jackiecrazy.wardance.skill.projectile.Ripper;
import jackiecrazy.wardance.skill.regenspirit.*;
import jackiecrazy.wardance.skill.shieldbash.Pummel;
import jackiecrazy.wardance.skill.styles.five.Sifu;
import jackiecrazy.wardance.skill.styles.three.*;
import jackiecrazy.wardance.skill.styles.two.*;
import jackiecrazy.wardance.utils.WarColors;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

import java.awt.*;
import java.util.function.Supplier;

@SuppressWarnings("unused")
public class WarSkills {

    public static ResourceLocation REGISTRY_NAME = new ResourceLocation(WarDance.MODID, "skills");
    public static Supplier<IForgeRegistry<Skill>> SUPPLIER;
    public static DeferredRegister<Skill> SKILLS = DeferredRegister.create(REGISTRY_NAME, WarDance.MODID);

    //===========================================================================================================//
    //                                                      Styles
    //===========================================================================================================//
    //public static final RegistryObject<Skill> SURVIVOR = SKILLS.register("survivor", ()->new Survivor().setChallenge());
    //public static final RegistryObject<Skill> REJUVENATE = SKILLS.register("rejuvenate", () -> new WarCry().setCategory(SkillColors.white));
    public static final RegistryObject<Skill> DEMON_HUNTER = SKILLS.register("demon_hunter", () -> new DemonHunter().setColor(Color.CYAN).setChallenge());
    public static final RegistryObject<Skill> TABULA_RASA = SKILLS.register("tabula_rasa", () -> new TabulaRasa().setColor(Color.WHITE));
    public static final RegistryObject<Skill> BOULDER_BRACE = SKILLS.register("boulder_brace", () -> new BoulderBrace().setColor(WarColors.DARK_GREEN));
    public static final RegistryObject<Skill> WIND_SCAR = SKILLS.register("wind_scar", () -> new WindScar().setColor(Color.CYAN));
    public static final RegistryObject<Skill> FLAME_DANCE = SKILLS.register("flame_dance", () -> new FlameDance().setColor(Color.ORANGE).setChallenge());
    public static final RegistryObject<Skill> FROST_FANG = SKILLS.register("frost_fang", () -> new FrostFang().setColor(Color.LIGHT_GRAY));
    public static final RegistryObject<Skill> TIMBERFALL = SKILLS.register("timberfall", () -> new Timberfall().setColor(Color.RED));
    public static final RegistryObject<Skill> PESTILENT_EDGE = SKILLS.register("pestilent_edge", () -> new PestilentEdge().setColor(WarColors.VIOLET));
    //public static final RegistryObject<Skill> DOPPELSOLDNER = SKILLS.register("doppelsoldner", () -> new Doppelsoldner());
    //public static final RegistryObject<Skill> GOLD_RUSH = SKILLS.register("gold_rush", () -> new GoldRush().setColor(WarColors.GOLD));
    //public static final RegistryObject<Skill> UNYIELDING_SPIRIT = SKILLS.register("unyielding_spirit", () -> new UnyieldingSpirit().setColor(WarColors.DARK_GREEN));
    public static final RegistryObject<Skill> DIONYSUS_WALK = SKILLS.register("walk_of_dionysus", () -> new WalkOfDionysus());
    //public static final RegistryObject<Skill> BLOOD_TAX = SKILLS.register("blood_tax", () -> new BloodTax());
    //public static final RegistryObject<Skill> UNSTABLE_SPIRIT = SKILLS.register("unstable_spirit", () -> new UnstableSpirit());
    //public static final RegistryObject<Skill> GAMBLERS_WHIMSY = SKILLS.register("gamblers_whimsy", () -> new GamblersWhimsy().setChallenge());
    public static final RegistryObject<Skill> SIFU = SKILLS.register("sifu", () -> new Sifu());


    //===========================================================================================================//
    //                                                      Skills
    //===========================================================================================================//
    //I tried many times, I really did, but healing is so far outside my hierarchy that I can't control it.
    //public static final RegistryObject<Skill> AMPUTATION = SKILLS.register("amputation", ()-> new  Judgment().setCategory(SkillColors.));
    //public static final RegistryObject<Skill> BACK_AND_FORTH = SKILLS.register("back_and_forth", () -> new Morale().setCategory(SkillColors.white));
    //public static final RegistryObject<Skill> BLACK_MARK = SKILLS.register("black_mark", () -> new Hex().setCategory(SkillColors.purple));
    //public static final RegistryObject<Skill> BRUTALIZE = SKILLS.register("brutalize", ()-> new  Brutalize().setCategory(SkillColors.));
    //public static final RegistryObject<Skill> CAPRICIOUS_STRIKE = SKILLS.register("capricious_strike", () -> new Feint().setCategory(SkillColors.orange));
    //public static final RegistryObject<Skill> CROWD_PLEASER = SKILLS.register("combo_breaker", ()-> new  ComboBreaker().setCategory(SkillColors.));
    //public static final RegistryObject<Skill> ELEMENTAL_MIGHT = SKILLS.register("elemental_might", () -> new CrownChampion.ElementalMight().setCategory(SkillColors.purple));
    //public static final RegistryObject<Skill> FEVER_DREAM = SKILLS.register("fever_dream", ()-> new  FeverDream().setCategory(SkillColors.));
    //public static final RegistryObject<Skill> HEAL_SHOCK = SKILLS.register("heal_shock", () -> new MementoMori.HealShock().setCategory(SkillColors.cyan));
    //public static final RegistryObject<Skill> HIDDEN_MIGHT = SKILLS.register("hidden_might", () -> new CrownChampion.HiddenMight().setCategory(SkillColors.gray));
    //public static final RegistryObject<Skill> LICHTENBERG_SCAR = SKILLS.register("lichtenberg_scar", ()-> new  LichtenbergScar().setCategory(SkillColors.));
    //public static final RegistryObject<Skill> POISE = SKILLS.register("poise", () -> new Poise().setCategory(SkillColors.green));
    //public static final RegistryObject<Skill> RECOVERY = SKILLS.register("recovery", () -> new Recovery().setCategory(SkillColors.green));
    //public static final RegistryObject<Skill> REVERSAL = SKILLS.register("reverse_grip", () -> new Grapple.ReverseGrip().setCategory(SkillColors.gray));
    //public static final RegistryObject<Skill> RUPTURE = SKILLS.register("rupture", () -> new CoupDeGrace.Rupture().setCategory(SkillColors.cyan));
    //public static final RegistryObject<Skill> SCORPION_STING = SKILLS.register("scorpion_sting", () -> new Feint.ScorpionSting().setCategory(SkillColors.purple));
    //public static final RegistryObject<Skill> SPEED_DEMON = SKILLS.register("speed_demon", () -> new SpeedDemon().setCategory(SkillColors.gray));
    //public static final RegistryObject<Skill> WEAPON_THROW = SKILLS.register("weapon_throw", ()-> new  HeavyBlow().setCategory(SkillColors.));


    public static final RegistryObject<Skill> AFTERIMAGE = SKILLS.register("afterimage", () -> new Afterimage().setCategory(SkillColors.gray));
    //public static final RegistryObject<Skill> APATHY = SKILLS.register("apathy", () -> new Apathy().setCategory(SkillColors.white).setChallenge());
    public static final RegistryObject<Skill> ARCHERS_PARADOX = SKILLS.register("archers_paradox", () -> new ArchersParadox().setCategory(SkillColors.cyan));
    //public static final RegistryObject<Skill> ARM_LOCK = SKILLS.register("lockdown", () -> new Lockdown().setCategory(SkillColors.green).setChallenge());
    public static final RegistryObject<Skill> BACKFLIP = SKILLS.register("backflip", () -> new Kick.Backflip().setCategory(SkillColors.gray).setChallenge());
    public static final RegistryObject<Skill> ACROBATICS = SKILLS.register("acrobatics", () -> new Acrobatics().setCategory(SkillColors.cyan));
    public static final RegistryObject<Skill> ASURA = SKILLS.register("asuras_wrath", () -> new Asura().setCategory(SkillColors.red).setChallenge());
    public static final RegistryObject<Skill> BABYLON = SKILLS.register("mirage_treasury", () -> new Babylon().setCategory(SkillColors.cyan));
    public static final RegistryObject<Skill> RISING_VENGEANCE = SKILLS.register("rising_vengeance", () -> new RisingVengeance().setCategory(SkillColors.white));
    public static final RegistryObject<Skill> BLOODLUST = SKILLS.register("bloodlust", () -> new MementoMori().setCategory(SkillColors.white));
    public static final RegistryObject<Skill> CONFIDENCE = SKILLS.register("confidence", () -> new Confidence().setCategory(SkillColors.green));
    ///public static final RegistryObject<Skill> CROWN_CHAMPION = SKILLS.register("crown_champion", () -> new CrownChampion().setCategory(SkillColors.white));
    public static final RegistryObject<Skill> CURSED_PALMS = SKILLS.register("cursed_palms", () -> new Throw.CursedPalms().setCategory(SkillColors.purple).setChallenge());
    public static final RegistryObject<Skill> CURSE_OF_ECHOES = SKILLS.register("curse_of_echoes", () -> new Hex.CurseOfEchoes().setCategory(SkillColors.purple));
    public static final RegistryObject<Skill> CURSE_OF_MISFORTUNE = SKILLS.register("curse_of_misfortune", () -> new Hex().setCategory(SkillColors.purple));
    //public static final RegistryObject<Skill> DANSE_MACABRE = SKILLS.register("danse_macabre", () -> new CoupDeGrace.DanseMacabre().setCategory(SkillColors.gray));
//    public static final RegistryObject<Skill> DECAPITATE = SKILLS.register("decapitate", () -> new CoupDeGrace().setCategory(SkillColors.gold));
    public static final RegistryObject<Skill> EARTHEN_SWEEP = SKILLS.register("earthen_sweep", () -> new EarthenSweep().setCategory(SkillColors.green));
    public static final RegistryObject<Skill> FATAL_CADENCE = SKILLS.register("fatal_cadence", () -> new FatalCadence().setCategory(SkillColors.white));
    public static final RegistryObject<Skill> FIERY_LUNGE = SKILLS.register("fiery_lunge", () -> new FieryLunge().setCategory(SkillColors.red));
    //public static final RegistryObject<Skill> FLURRY = SKILLS.register("flurry", () -> new Flurry().setCategory(SkillColors.azure));
    public static final RegistryObject<Skill> JACKPOT = SKILLS.register("jackpot_marksman", () -> new JackpotMarksman().setCategory(SkillColors.gold));
    public static final RegistryObject<Skill> IRON_WALTZ = SKILLS.register("iron_pirouette", () -> new IronWaltz().setCategory(SkillColors.azure));
    public static final RegistryObject<Skill> TIME_STOP = SKILLS.register("time_stop", () -> new TimeStop().setCategory(SkillColors.gray));
    public static final RegistryObject<Skill> FOLLOWUP = SKILLS.register("followup", () -> new Feint().setCategory(SkillColors.white));
    //public static final RegistryObject<Skill> FOOT_SLAM = SKILLS.register("foot_slam", () -> new ShieldBash.FootSlam().setCategory(SkillColors.gray));
    ///public static final RegistryObject<Skill> FRENZY = SKILLS.register("frenzy", () -> new CoupDeGrace.Frenzy().setCategory(SkillColors.azure));
    public static final RegistryObject<Skill> SALT_THE_WOUND = SKILLS.register("salt_the_wound", () -> new SaltTheWound().setCategory(SkillColors.purple));
    public static final RegistryObject<Skill> GANGRENE = SKILLS.register("gangrene", () -> new Hex.Gangrene().flagConsumer().setCategory(SkillColors.purple));
    public static final RegistryObject<Skill> IRON_CHOP = SKILLS.register("iron_chop", () -> new IronChop().setCategory(SkillColors.gray));
    public static final RegistryObject<Skill> ITCHY_CURSE = SKILLS.register("itchy_curse", () -> new ItchyCurse().setCategory(SkillColors.purple));
    public static final RegistryObject<Skill> LADY_LUCK = SKILLS.register("lady_luck", () -> new LadyLuck().setCategory(SkillColors.gold));
    public static final RegistryObject<Skill> LEVERAGE = SKILLS.register("leverage", () -> new HeavyBlow.Leverage().setCategory(SkillColors.cyan).setChallenge());
    public static final RegistryObject<Skill> MIKIRI = SKILLS.register("mikiri", () -> new Mikiri().setCategory(SkillColors.azure));
    public static final RegistryObject<Skill> MOMENTUM = SKILLS.register("momentum", () -> new Momentum().setCategory(SkillColors.azure));
    public static final RegistryObject<Skill> MONTANTE = SKILLS.register("montante", () -> new Montante().setCategory(SkillColors.green));
    public static final RegistryObject<Skill> NATURAL_SPRINTER = SKILLS.register("natural_sprinter", () -> new NaturalSprinter().setCategory(SkillColors.red));
    public static final RegistryObject<Skill> NECROSIS = SKILLS.register("necrosis", () -> new Necrosis().setCategory(SkillColors.purple).setChallenge());
//    public static final RegistryObject<Skill> OVERBEAR = SKILLS.register("overbear", () -> new Overbear().setCategory(SkillColors.red));
    public static final RegistryObject<Skill> OVERPOWER = SKILLS.register("overpower", () -> new Overpower().flagConsumer().setCategory(SkillColors.red));
    public static final RegistryObject<Skill> PETRIFY = SKILLS.register("petrify", () -> new Petrify().flagConsumer().setCategory(SkillColors.purple));
    public static final RegistryObject<Skill> PHANTOM_DIVE = SKILLS.register("phantom_dive", () -> new PhantomDive().setCategory(SkillColors.gray).setChallenge());
    public static final RegistryObject<Skill> POUND_OF_FLESH = SKILLS.register("pound_of_flesh", () -> new PoundOfFlesh().setCategory(SkillColors.red));
    //public static final RegistryObject<Skill> PRIDEFUL_MIGHT = SKILLS.register("prideful_might", () -> new CrownChampion.PridefulMight().setCategory(SkillColors.gold).setChallenge());
    public static final RegistryObject<Skill> PUMMEL = SKILLS.register("pummel", () -> new Pummel().setCategory(SkillColors.white).setChallenge());
    public static final RegistryObject<Skill> QUICKSWITCH = SKILLS.register("sleight_of_hand", () -> new Switchup().setCategory(SkillColors.azure));
    public static final RegistryObject<Skill> RAPID_CLOTTING = SKILLS.register("rapid_clotting", () -> new MementoMori.RapidClotting().setCategory(SkillColors.green));
    public static final RegistryObject<Skill> REAPING = SKILLS.register("reaping", () -> new CoupDeGrace.ReapersLaugh().setCategory(SkillColors.red));
    public static final RegistryObject<Skill> REINVIGORATE = SKILLS.register("bite_the_dust", () -> new BiteTheDust().setCategory(SkillColors.green).setChallenge());
    //public static final RegistryObject<Skill> RETURN_TO_SENDER = SKILLS.register("return_to_sender", () -> new ReturnToSender().setCategory(SkillColors.white));
    //public static final RegistryObject<Skill> RIM_PUNCH = SKILLS.register("rim_punch", () -> new ShieldBash.RimPunch().setCategory(SkillColors.cyan));
    public static final RegistryObject<Skill> SABATON_SMASH = SKILLS.register("sabaton_smash", () -> new SabatonSmash().setCategory(SkillColors.red).setChallenge());
    public static final RegistryObject<Skill> SELFISH_MASCOT = SKILLS.register("selfish_mascot", () -> new SelfishMascot().setCategory(SkillColors.gold).setChallenge());
    public static final RegistryObject<Skill> SHADOWLESS_KICK = SKILLS.register("shadowless_kick", () -> new ShadowlessKick().setCategory(SkillColors.azure).setChallenge());
    public static final RegistryObject<Skill> SHADOW_DIVE = SKILLS.register("shadow_dive", () -> new ShadowDive().setCategory(SkillColors.gray));
    public static final RegistryObject<Skill> SHIELD_CRUSH = SKILLS.register("shield_crush", () -> new ShieldCrush().setCategory(SkillColors.green));
    public static final RegistryObject<Skill> SILENCER = SKILLS.register("silencer", () -> new Silencer().setCategory(SkillColors.gray));
    public static final RegistryObject<Skill> SMIRKING_SHADOW = SKILLS.register("smirking_shadow", () -> new Feint.SmirkingShadow().setCategory(SkillColors.gray));
    public static final RegistryObject<Skill> SPIRIT_RESONANCE = SKILLS.register("spirit_resonance", () -> new Feint.SpiritResonance().setCategory(SkillColors.azure));
    public static final RegistryObject<Skill> STAGGER = SKILLS.register("stagger", () -> new Stagger().setCategory(SkillColors.red));
    public static final RegistryObject<Skill> STATIC_DISCHARGE = SKILLS.register("static_discharge", () -> new MementoMori.StaticDischarge().flagConsumer().setCategory(SkillColors.cyan).setChallenge());
    //public static final RegistryObject<Skill> SUBMISSION = SKILLS.register("submission", () -> new Submission().setCategory(SkillColors.green));
    public static final RegistryObject<Skill> SUPLEX = SKILLS.register("suplex", () -> new Grapple.Suplex().setCategory(SkillColors.red));
    public static final RegistryObject<Skill> PICKPOCKET = SKILLS.register("pickpocket", () -> new Pickpocket().setCategory(SkillColors.gold));
    public static final RegistryObject<Skill> TACKLE = SKILLS.register("tackle", () -> new Tackle().setCategory(SkillColors.green));
    public static final RegistryObject<Skill> THROW = SKILLS.register("throw", () -> new Throw().setCategory(SkillColors.cyan));
    public static final RegistryObject<Skill> TORNADO = SKILLS.register("tornado", () -> new Tornado().setCategory(SkillColors.cyan).setChallenge());
    public static final RegistryObject<Skill> TRAMPLE = SKILLS.register("trample", () -> new Trample().setCategory(SkillColors.white).setChallenge());
    public static final RegistryObject<Skill> UNRAVEL = SKILLS.register("unravel", () -> new Hex.Unravel().flagConsumer().setCategory(SkillColors.purple));
    public static final RegistryObject<Skill> TAUNT = SKILLS.register("taunt", () -> new Taunt().setCategory(SkillColors.green).setChallenge());
    public static final RegistryObject<Skill> VENGEFUL_MIGHT = SKILLS.register("vengeful_might", () -> new CrownChampion.VengefulMight().setCategory(SkillColors.green));
    public static final RegistryObject<Skill> VIRAL_DECAY = SKILLS.register("viral_decay", () -> new ViralDecay().setCategory(SkillColors.purple));
    public static final RegistryObject<Skill> VITAL_STRIKE = SKILLS.register("vital_strike", () -> new HeavyBlow().setCategory(SkillColors.white));
    public static final RegistryObject<Skill> WATER_UPPERCUT = SKILLS.register("water_uppercut", () -> new WaterUppercut().setCategory(SkillColors.cyan));
    public static final RegistryObject<Skill> WOODEN_JAB = SKILLS.register("wooden_jab", () -> new WoodenJab().setCategory(SkillColors.azure));
    //public static final RegistryObject<Skill> WRESTLE = SKILLS.register("wrestle", () -> new Wrestle().setCategory(SkillColors.azure).setChallenge());
    //public static final RegistryObject<Skill> LUNGE = SKILLS.register("lunge", () -> new Lunge().setCategory(SkillColors.cyan));
    public static final RegistryObject<Skill> POUNCE = SKILLS.register("pounce", () -> new Pounce().setCategory(SkillColors.gray));
    //public static final RegistryObject<Skill> WIND_SHOT = SKILLS.register("wind_shot", () -> new WindShot().setCategory(SkillColors.cyan));
    public static final RegistryObject<Skill> COUNTERSHOT = SKILLS.register("countershot", () -> new Countershot().setCategory(SkillColors.cyan));
    public static final RegistryObject<Skill> RIPPER = SKILLS.register("ripper", () -> new Ripper().setCategory(SkillColors.cyan));
    public static final RegistryObject<Skill> SPOILS = SKILLS.register("split_the_spoils", () -> new SplitTheSpoils().setCategory(SkillColors.gold));
    public static final RegistryObject<Skill> PLUNDER = SKILLS.register("plunder", () -> new HeavyBlow.Plunder().setCategory(SkillColors.gold));

}

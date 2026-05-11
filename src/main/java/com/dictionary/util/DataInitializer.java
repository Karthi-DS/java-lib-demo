package com.dictionary.util;

import com.dictionary.models.Word;
import com.dictionary.service.DictionaryManager;

/**
 * DataInitializer Class - Design Principle: Factory Pattern, Utility Class
 * 
 * TERMINOLOGY (100+ words):
 * 
 * Factory Pattern: A creational design pattern that creates objects without exposing the creation logic.
 * It provides an interface for creating families of related or dependent objects. Factory method patterns
 * delegate instantiation to subclasses, promoting loose coupling. This pattern is useful when object creation
 * is complex or when you want to centralize object creation logic. It improves code maintainability by keeping
 * object creation logic separate from business logic. Different factory implementations can be swapped easily,
 * enabling polymorphic object creation and making testing easier through mock factories.
 * 
 * Utility Class: A class containing only static methods and constants, typically without state. Utility classes
 * provide commonly used functions and are never instantiated. The private constructor prevents instantiation.
 * Utility classes promote code reuse and keep related functionality together in a single place. They serve as
 * namespaces for related functions, improving code organization. Common examples include Math, Collections, and
 * Arrays classes in Java standard library. Utility classes make the API cleaner by grouping related operations.
 * 
 * Static Methods: Methods that belong to the class rather than instances, callable without creating an object.
 * Static methods are useful for utility functions, factory methods, and helper functions. They cannot access
 * instance variables or use 'this' keyword. Static methods are loaded into memory once and shared across all
 * instances, making them memory-efficient. They improve readability by clearly indicating stateless behavior.
 * Overusing static methods can make testing difficult and violate object-oriented principles.
 * 
 * Initialization: The process of setting up initial state when an object is created or a class is loaded. For
 * instances, initialization happens in constructors; for static members, it happens in static blocks. Proper
 * initialization ensures objects start in valid states. Lazy initialization defers initialization until needed,
 * improving startup performance. Double-checked locking is a technique for thread-safe lazy initialization.
 * Initialization order matters in Java and must be carefully managed to prevent unexpected behavior.
 */
public class DataInitializer {
    
    // Private constructor - Utility class cannot be instantiated
    private DataInitializer() {
        throw new AssertionError("Cannot instantiate utility class");
    }

    /**
     * Initialize dictionary with 100+ words and their multiple meanings
     */
    public static void initializeDictionary() {
        DictionaryManager manager = DictionaryManager.getInstance();

        // 1. Abandon
        Word abandon = new Word("abandon", "Verb", "From Old French", "He decided to abandon the project");
        abandon.addMeaning("To leave someone or something permanently, especially when you are responsible for looking after them");
        abandon.addMeaning("To stop doing something before it is finished, especially when it is difficult");
        abandon.addMeaning("To give up completely; to cease efforts or involvement with something or someone");
        manager.addWord(abandon);

        // 2. Abate
        Word abate = new Word("abate", "Verb", "From Latin 'abattere'", "The storm began to abate");
        abate.addMeaning("To become less strong or widespread; to reduce in intensity");
        abate.addMeaning("To reduce or remove something unwanted, such as pollution or noise");
        abate.addMeaning("Legal term: to end or nullify a legal action or charge");
        manager.addWord(abate);

        // 3. Aberration
        Word aberration = new Word("aberration", "Noun", "From Latin 'aberrare'", "His behavior was an aberration");
        aberration.addMeaning("Something that is unusual, unexpected, or different from what is normal");
        aberration.addMeaning("A deviation from the norm; an exception to the rule");
        aberration.addMeaning("In astronomy, the apparent displacement of a star due to Earth's motion");
        manager.addWord(aberration);

        // 4. Abeyance
        Word abeyance = new Word("abeyance", "Noun", "From Old French 'abaiance'", "The project is in abeyance");
        abeyance.addMeaning("A state of suspension or inactivity; a temporary pause in something");
        abeyance.addMeaning("Legal term: a state where a title or property is temporarily undetermined");
        abeyance.addMeaning("A condition where something is withheld or postponed indefinitely");
        manager.addWord(abeyance);

        // 5. Abhor
        Word abhor = new Word("abhor", "Verb", "From Latin 'abhorrere'", "I abhor violence");
        abhor.addMeaning("To regard with intense hatred or disgust; to find something extremely repulsive");
        abhor.addMeaning("To dislike intensely and deeply; to feel strong aversion toward");
        abhor.addMeaning("To reject strongly; to view with extreme disapproval");
        manager.addWord(abhor);

        // 6. Abide
        Word abide = new Word("abide", "Verb", "From Old English 'abidan'", "I will abide by the rules");
        abide.addMeaning("To accept or follow a rule, decision, or instruction willingly");
        abide.addMeaning("To remain or last; to stay in a place for a period of time");
        abide.addMeaning("To tolerate or endure something; to put up with something");
        manager.addWord(abide);

        // 7. Ability
        Word ability = new Word("ability", "Noun", "From Latin 'habilis'", "She has the ability to lead");
        ability.addMeaning("The power, skill, means, or opportunity to accomplish something");
        ability.addMeaning("A talent or skill acquired through training and experience");
        ability.addMeaning("Legal or professional capacity to perform actions");
        manager.addWord(ability);

        // 8. Ablate
        Word ablate = new Word("ablate", "Verb", "From Latin 'ablatus'", "The meteor will ablate upon entry");
        ablate.addMeaning("To remove or vaporize through erosion or melting, especially by heat");
        ablate.addMeaning("Medical term: to remove or destroy tissue through surgery or technology");
        ablate.addMeaning("To wear away gradually through friction or other mechanical means");
        manager.addWord(ablate);

        // 9. Ablaze
        Word ablaze = new Word("ablaze", "Adjective", "From 'a' + 'blaze'", "The building was ablaze");
        ablaze.addMeaning("Burning with fire; in flames or on fire");
        ablaze.addMeaning("Filled with light or color; shining brightly and intensely");
        ablaze.addMeaning("Figuratively, filled with excitement, anger, or passionate feeling");
        manager.addWord(ablaze);

        // 10. Able
        Word able = new Word("able", "Adjective", "From Latin 'habilis'", "I am able to help you");
        able.addMeaning("Having the power, skill, means, or opportunity to accomplish something");
        able.addMeaning("Possessing talent, competence, or capacity to perform well");
        able.addMeaning("Legal term: having the right or authority to do something");
        manager.addWord(able);

        // 11. Ablution
        Word ablution = new Word("ablution", "Noun", "From Latin 'ablutio'", "Morning ablution is refreshing");
        ablution.addMeaning("The act of washing or cleansing the body or specific parts");
        ablution.addMeaning("A ceremonial washing in religious practices or rituals");
        ablution.addMeaning("In medical contexts, the washing of wounds or affected areas");
        manager.addWord(ablution);

        // 12. Abnegate
        Word abnegate = new Word("abnegate", "Verb", "From Latin 'abnegare'", "He chose to abnegate his claims");
        abnegate.addMeaning("To renounce or reject solemnly; to refuse to accept or fulfill");
        abnegate.addMeaning("To deny or disown; to disclaim responsibility for something");
        abnegate.addMeaning("To restrain oneself; to practice self-denial or restraint");
        manager.addWord(abnegate);

        // 13. Abnormality
        Word abnormality = new Word("abnormality", "Noun", "From Latin 'abnormis'", "The test revealed an abnormality");
        abnormality.addMeaning("Something that is unusual, unexpected, or does not fit the pattern");
        abnormality.addMeaning("A deviation from the normal or average; an irregularity");
        abnormality.addMeaning("Medical term: a structural or functional deviation from the norm");
        manager.addWord(abnormality);

        // 14. Aboard
        Word aboard = new Word("aboard", "Preposition", "From 'a' + 'board'", "Welcome aboard the ship");
        aboard.addMeaning("On or in a ship, aircraft, train, or other vehicle");
        aboard.addMeaning("Participating in or part of an organization or project");
        aboard.addMeaning("Located on the side of a ship, as opposed to on land");
        manager.addWord(aboard);

        // 15. Abode
        Word abode = new Word("abode", "Noun", "From Old English 'abod'", "This is my abode");
        abode.addMeaning("A place of residence; a house, home, or dwelling place");
        abode.addMeaning("A temporary stay or visit in a particular location");
        abode.addMeaning("Past tense of 'abide'; remained or stayed in a place");
        manager.addWord(abode);

        // 16. Abolish
        Word abolish = new Word("abolish", "Verb", "From Latin 'abolere'", "The government abolished the law");
        abolish.addMeaning("To formally put an end to a system, practice, or institution");
        abolish.addMeaning("To officially eliminate or do away with something completely");
        abolish.addMeaning("To annul or repeal a law or regulation; to eliminate entirely");
        manager.addWord(abolish);

        // 17. Abomination
        Word abomination = new Word("abomination", "Noun", "From Latin 'abominari'", "Slavery was an abomination");
        abomination.addMeaning("Something that is regarded with extreme hatred and disgust");
        abomination.addMeaning("An act or behavior that is deeply offensive or immoral");
        abomination.addMeaning("Religious term: something considered sinful or unholy");
        manager.addWord(abomination);

        // 18. Aboriginal
        Word aboriginal = new Word("aboriginal", "Adjective", "From Latin 'ab origine'", "The aboriginal people");
        aboriginal.addMeaning("Native to or indigenous to a place from the earliest times");
        aboriginal.addMeaning("Relating to the original or native inhabitants of a region");
        aboriginal.addMeaning("Primitive or existing from the beginning; original");
        manager.addWord(aboriginal);

        // 19. Abort
        Word abort = new Word("abort", "Verb", "From Latin 'abortire'", "We had to abort the mission");
        abort.addMeaning("To terminate a pregnancy before the fetus is viable");
        abort.addMeaning("To end or cancel an activity or process before completion");
        abort.addMeaning("Computing term: to stop execution of a program or operation");
        manager.addWord(abort);

        // 20. Abound
        Word abound = new Word("abound", "Verb", "From Latin 'abundare'", "Fish abound in this river");
        abound.addMeaning("To exist or be present in large numbers or quantities");
        abound.addMeaning("To be rich or well-supplied with something");
        abound.addMeaning("To overflow with; to be full of or plentiful");
        manager.addWord(abound);

        // 21. About
        Word about = new Word("about", "Preposition", "From Old English", "Tell me about yourself");
        about.addMeaning("Concerning or relating to; having as the subject of discussion");
        about.addMeaning("Approximately; roughly; nearly a certain quantity or time");
        about.addMeaning("On the verge of; on the point of doing something");
        manager.addWord(about);

        // 22. Above
        Word above = new Word("above", "Preposition", "From Old English", "The sky above us");
        above.addMeaning("At a higher position than something else; over");
        above.addMeaning("Higher in rank, status, or authority than someone");
        above.addMeaning("More than a specified number or amount; exceeding");
        manager.addWord(above);

        // 23. Abrade
        Word abrade = new Word("abrade", "Verb", "From Latin 'abradere'", "The sand will abrade the surface");
        abrade.addMeaning("To scrape or wear away by friction or erosion");
        abrade.addMeaning("To irritate or chafe skin through rubbing or friction");
        abrade.addMeaning("Medical term: to remove superficial tissue by scraping");
        manager.addWord(abrade);

        // 24. Abrasive
        Word abrasive = new Word("abrasive", "Adjective", "From Latin 'abrasivus'", "He had an abrasive personality");
        abrasive.addMeaning("Rough or capable of wearing away by friction");
        abrasive.addMeaning("Harsh or discordant in tone; causing irritation or offense");
        abrasive.addMeaning("A substance used for grinding, polishing, or cleaning");
        manager.addWord(abrasive);

        // 25. Abreact
        Word abreact = new Word("abreact", "Verb", "From Latin 'ab' + 'reactio'", "The patient began to abreact");
        abreact.addMeaning("Psychology: to release repressed emotions through physical or verbal expression");
        abreact.addMeaning("To act out emotions or trauma as part of therapeutic treatment");
        abreact.addMeaning("To experience cathartic release of emotional tension");
        manager.addWord(abreact);

        // 26. Abridge
        Word abridge = new Word("abridge", "Verb", "From Latin 'abbreviare'", "The editor abridged the novel");
        abridge.addMeaning("To shorten a written work while keeping its essential meaning");
        abridge.addMeaning("To reduce in length; to condense or abbreviate");
        abridge.addMeaning("To deprive someone of a right or privilege; to curtail");
        manager.addWord(abridge);

        // 27. Abroad
        Word abroad = new Word("abroad", "Adverb", "From 'a' + 'broad'", "She traveled abroad for years");
        abroad.addMeaning("In or to a foreign country or countries; outside one's home country");
        abroad.addMeaning("Widely scattered or distributed; spread over a wide area");
        abroad.addMeaning("In circulation; circulating among many people");
        manager.addWord(abroad);

        // 28. Abrogate
        Word abrogate = new Word("abrogate", "Verb", "From Latin 'abrogare'", "The new law abrogated the old one");
        abrogate.addMeaning("To formally repeal or abolish a law, right, or formal agreement");
        abrogate.addMeaning("To reject or disown; to renounce responsibility");
        abrogate.addMeaning("To put an end to; to terminate completely");
        manager.addWord(abrogate);

        // 29. Abrupt
        Word abrupt = new Word("abrupt", "Adjective", "From Latin 'abruptus'", "His departure was abrupt");
        abrupt.addMeaning("Sudden and unexpected; happening without warning");
        abrupt.addMeaning("Steep or precipitous in slope; having a sharp angle");
        abrupt.addMeaning("Curt or brief in speech; lacking smoothness or politeness");
        manager.addWord(abrupt);

        // 30. Abscess
        Word abscess = new Word("abscess", "Noun", "From Latin 'abscessus'", "The tooth developed an abscess");
        abscess.addMeaning("Medical term: a localized collection of pus surrounded by inflamed tissue");
        abscess.addMeaning("A pocket of infection that forms in response to bacterial invasion");
        abscess.addMeaning("Any confined area of suppuration in body tissue");
        manager.addWord(abscess);

        // 31. Abscind
        Word abscind = new Word("abscind", "Verb", "From Latin 'abscindere'", "The surgeon abscinded the tissue");
        abscind.addMeaning("To cut off or sever something from the main body");
        abscind.addMeaning("Botanical term: a separation of plant parts through cutting");
        abscind.addMeaning("To amputate or surgically remove tissue");
        manager.addWord(abscind);

        // 32. Abscissa
        Word abscissa = new Word("abscissa", "Noun", "From Latin 'abscissa'", "Plot the abscissa on the graph");
        abscissa.addMeaning("Mathematics: the x-coordinate of a point on a graph");
        abscissa.addMeaning("The horizontal axis in a coordinate system");
        abscissa.addMeaning("A measurement along the horizontal axis of a plot");
        manager.addWord(abscissa);

        // 33. Abscond
        Word abscond = new Word("abscond", "Verb", "From Latin 'abscondere'", "The thief absconded with the money");
        abscond.addMeaning("To leave secretly and hide to avoid detection or arrest");
        abscond.addMeaning("To run away with something valuable or someone's property");
        abscond.addMeaning("To flee hastily to avoid punishment or responsibility");
        manager.addWord(abscond);

        // 34. Absence
        Word absence = new Word("absence", "Noun", "From Latin 'absentia'", "Your absence was noticed");
        absence.addMeaning("The state or condition of not being present in a place");
        absence.addMeaning("The lack or non-existence of something; a gap or void");
        absence.addMeaning("The period of time during which someone is absent");
        manager.addWord(absence);

        // 35. Absent
        Word absent = new Word("absent", "Adjective", "From Latin 'absens'", "He was absent from school");
        absent.addMeaning("Not present in a place; away or missing");
        absent.addMeaning("Lacking or deficient in; not being present or found");
        absent.addMeaning("Inattentive or absent-minded; not focused on the present");
        manager.addWord(absent);

        // 36. Absinthe
        Word absinthe = new Word("absinthe", "Noun", "From French", "He ordered absinthe at the bar");
        absinthe.addMeaning("A bitter green alcoholic spirit flavored with wormwood");
        absinthe.addMeaning("A plant (wormwood) used to make the alcoholic drink");
        absinthe.addMeaning("Historically associated with 19th-century French culture");
        manager.addWord(absinthe);

        // 37. Absolute
        Word absolute = new Word("absolute", "Adjective", "From Latin 'absolutus'", "He made an absolute decision");
        absolute.addMeaning("Not relative or comparative; total and complete");
        absolute.addMeaning("Independent of anything else; viewed or existing alone");
        absolute.addMeaning("Having unlimited authority or power; unrestricted");
        manager.addWord(absolute);

        // 38. Absolution
        Word absolution = new Word("absolution", "Noun", "From Latin 'absolutio'", "He sought absolution for his sins");
        absolution.addMeaning("Formal remission or forgiveness of guilt or punishment for sins");
        absolution.addMeaning("Ecclesiastical term: formal declaration by a priest of forgiveness");
        absolution.addMeaning("Release from responsibility or obligation; formal pardon");
        manager.addWord(absolution);

        // 39. Absolutism
        Word absolutism = new Word("absolutism", "Noun", "From 'absolute'", "The monarchy practiced absolutism");
        absolutism.addMeaning("A system of government where the ruler has unlimited power");
        absolutism.addMeaning("The principle that only one view or standard is absolutely valid");
        absolutism.addMeaning("Philosophy: the doctrine that absolute truth or values exist");
        manager.addWord(absolutism);

        // 40. Absolve
        Word absolve = new Word("absolve", "Verb", "From Latin 'absolvere'", "The priest absolved him of his sins");
        absolve.addMeaning("To formally declare someone free from guilt or responsibility");
        absolve.addMeaning("To release someone from an obligation or duty");
        absolve.addMeaning("Religious term: to give absolution or forgiveness of sins");
        manager.addWord(absolve);

        // 41. Absorb
        Word absorb = new Word("absorb", "Verb", "From Latin 'absorbere'", "The cloth will absorb the water");
        absorb.addMeaning("To soak up or take in liquid; to cause to be soaked up");
        absorb.addMeaning("To take something in mentally; to assimilate knowledge");
        absorb.addMeaning("To use up or employ completely; to occupy entirely");
        manager.addWord(absorb);

        // 42. Absorbent
        Word absorbent = new Word("absorbent", "Adjective", "From 'absorb'", "Cotton is very absorbent");
        absorbent.addMeaning("Capable of soaking up or absorbing liquid or moisture");
        absorbent.addMeaning("A material with the ability to absorb and hold liquids");
        absorbent.addMeaning("Able to engross the attention or energy of someone");
        manager.addWord(absorbent);

        // 43. Abstain
        Word abstain = new Word("abstain", "Verb", "From Latin 'abstinere'", "I abstain from alcohol");
        abstain.addMeaning("To refrain from indulging in something, especially food or drink");
        abstain.addMeaning("To formally decline to vote on a matter");
        abstain.addMeaning("To hold back; to resist the temptation or urge to do something");
        manager.addWord(abstain);

        // 44. Abstemious
        Word abstemious = new Word("abstemious", "Adjective", "From Latin 'abstemius'", "He lived an abstemious life");
        abstemious.addMeaning("Eating and drinking sparingly; moderate in consumption");
        abstemious.addMeaning("Characterized by or showing self-restraint and frugality");
        abstemious.addMeaning("Avoiding excess; sparing in indulgence or expense");
        manager.addWord(abstemious);

        // 45. Abstention
        Word abstention = new Word("abstention", "Noun", "From 'abstain'", "His abstention from voting was noted");
        abstention.addMeaning("The practice of restraining oneself from indulging");
        abstention.addMeaning("Formal refusal to vote; a vote of neither yes nor no");
        abstention.addMeaning("The act of deliberately refraining from something");
        manager.addWord(abstention);

        // 46. Abstinence
        Word abstinence = new Word("abstinence", "Noun", "From Latin 'abstinentia'", "She practices abstinence");
        abstinence.addMeaning("The practice of restraining oneself from indulging in something");
        abstinence.addMeaning("Complete refusal to consume alcohol, drugs, or certain foods");
        abstinence.addMeaning("Voluntary self-denial; refraining from gratification");
        manager.addWord(abstinence);

        // 47. Abstract
        Word abstractWord = new Word("abstract", "Adjective", "From Latin 'abstractus'", "The concept is abstract");
        abstractWord.addMeaning("Existing in thought or theory; not concrete or practical");
        abstractWord.addMeaning("Concerned with ideas or general principles rather than specific details");
        abstractWord.addMeaning("Art term: non-representational; not depicting recognizable objects");
        manager.addWord(abstractWord);

        // 48. Abstraction
        Word abstraction = new Word("abstraction", "Noun", "From 'abstract'", "His mind was lost in abstraction");
        abstraction.addMeaning("The quality of being abstract; existing in thought only");
        abstraction.addMeaning("A general concept or principle derived from specific instances");
        abstraction.addMeaning("A summary or shortened version; an abridgement of a longer work");
        manager.addWord(abstraction);

        // 49. Abstruse
        Word abstruse = new Word("abstruse", "Adjective", "From Latin 'abstrusus'", "His writing is abstruse");
        abstruse.addMeaning("Difficult to understand; complex or obscure in meaning");
        abstruse.addMeaning("Beyond ordinary comprehension; requiring deep thought");
        abstruse.addMeaning("Dealing with profound or recondite subjects");
        manager.addWord(abstruse);

        // 50. Absurd
        Word absurd = new Word("absurd", "Adjective", "From Latin 'absurdus'", "That idea is absurd");
        absurd.addMeaning("Utterly ridiculous or unreasonable; contrary to logic");
        absurd.addMeaning("Philosophically, the conflict between human searching for meaning and the indifferent universe");
        absurd.addMeaning("Comically or obviously unreasonable; manifestly inconsistent with reason");
        manager.addWord(absurd);

        // 51. Abundance
        Word abundance = new Word("abundance", "Noun", "From Latin 'abundantia'", "There was an abundance of food");
        abundance.addMeaning("A very large quantity of something; more than enough");
        abundance.addMeaning("The state of being abundant; having plenty");
        abundance.addMeaning("Plentifulness; overflowing supply or affluence");
        manager.addWord(abundance);

        // 52. Abundant
        Word abundant = new Word("abundant", "Adjective", "From Latin 'abundans'", "Fish are abundant in this lake");
        abundant.addMeaning("Existing or available in large quantities; plentiful");
        abundant.addMeaning("Wealthy or rich; having plenty of something");
        abundant.addMeaning("Occurring in great numbers or amounts");
        manager.addWord(abundant);

        // 53. Abuse
        Word abuse = new Word("abuse", "Verb", "From Latin 'abusus'", "Do not abuse this privilege");
        abuse.addMeaning("To treat with cruelty or violence; to maltreat physically or emotionally");
        abuse.addMeaning("To use something improperly or excessively; to misuse");
        abuse.addMeaning("To insult or speak harshly to someone; to revile");
        manager.addWord(abuse);

        // 54. Abut
        Word abut = new Word("abut", "Verb", "From Old French 'abouter'", "My property abuts the river");
        abut.addMeaning("To adjoin or be adjacent to; to border on or touch");
        abut.addMeaning("Legal term: to be next to or in contact with a property");
        abut.addMeaning("To be situated at the edge or boundary of something");
        manager.addWord(abut);

        // 55. Abutment
        Word abutment = new Word("abutment", "Noun", "From 'abut'", "The bridge abutment supports the structure");
        abutment.addMeaning("Architecture: a structure that borders and supports a bridge or arch");
        abutment.addMeaning("Something that abuts or adjoins another structure");
        abutment.addMeaning("Engineering: the part that bears the pressure of something");
        manager.addWord(abutment);

        // 56. Abysm
        Word abysm = new Word("abysm", "Noun", "From Greek 'abyssos'", "He stared into the abysm");
        abysm.addMeaning("A deep chasm or abyss; a seemingly bottomless pit");
        abysm.addMeaning("Any immensely deep or seemingly bottomless space");
        abysm.addMeaning("A state of complete despair or moral corruption");
        manager.addWord(abysm);

        // 57. Abysmal
        Word abysmal = new Word("abysmal", "Adjective", "From 'abysm'", "The conditions were abysmal");
        abysmal.addMeaning("Appallingly bad; extremely poor or terrible");
        abysmal.addMeaning("Extremely low or profound; of immense depth");
        abysmal.addMeaning("Relating to or resembling an abyss");
        manager.addWord(abysmal);

        // 58. Abyss
        Word abyss = new Word("abyss", "Noun", "From Greek 'abyssos'", "The abyss was dark and mysterious");
        abyss.addMeaning("A seemingly bottomless gulf or pit; a chasm of great depth");
        abyss.addMeaning("An immense depth or void; infinite darkness or emptiness");
        abyss.addMeaning("A desperate or hopeless situation; the depths of despair");
        manager.addWord(abyss);

        // 59. Acacia
        Word acacia = new Word("acacia", "Noun", "From Greek 'akakia'", "The acacia tree thrives in dry climates");
        acacia.addMeaning("A tropical or subtropical shrub or tree with feathery leaves");
        acacia.addMeaning("Wood from the acacia tree, used for various purposes");
        acacia.addMeaning("A gum obtained from certain acacia trees, used in adhesives");
        manager.addWord(acacia);

        // 60. Academic
        Word academic = new Word("academic", "Adjective", "From Greek 'akademikos'", "This is an academic question");
        academic.addMeaning("Relating to education, learning, or scholarly research");
        academic.addMeaning("Pursuing knowledge for its own sake rather than practical application");
        academic.addMeaning("Theoretical or formal; having little practical value");
        manager.addWord(academic);

        // 61. Academician
        Word academician = new Word("academician", "Noun", "From 'academic'", "She is an academician");
        academician.addMeaning("A member of an academy or scholarly institution");
        academician.addMeaning("A person engaged in academic pursuits or scholarship");
        academician.addMeaning("A scholar who adheres strictly to traditional academic rules");
        manager.addWord(academician);

        // 62. Academy
        Word academy = new Word("academy", "Noun", "From Greek 'akademeia'", "He graduated from the academy");
        academy.addMeaning("An institution for advanced learning or specialized training");
        academy.addMeaning("A society or association for promoting arts, sciences, or literature");
        academy.addMeaning("Historically, the school of Plato in ancient Athens");
        manager.addWord(academy);

        // 63. Acanthus
        Word acanthus = new Word("acanthus", "Noun", "From Greek 'akantha'", "The column is decorated with acanthus");
        acanthus.addMeaning("Architecture: an ornamental representation of the acanthus plant leaves");
        acanthus.addMeaning("A plant with spiny leaves native to the Mediterranean");
        acanthus.addMeaning("Decorative motif featuring stylized leaves on capitals");
        manager.addWord(acanthus);

        // 64. Accede
        Word accede = new Word("accede", "Verb", "From Latin 'accedere'", "They acceded to our demands");
        accede.addMeaning("To agree or consent to something, usually reluctantly");
        accede.addMeaning("To assume office or power; to come into possession of");
        accede.addMeaning("Formal acceptance of terms or conditions");
        manager.addWord(accede);

        // 65. Accelerate
        Word accelerate = new Word("accelerate", "Verb", "From Latin 'accelerare'", "The car will accelerate quickly");
        accelerate.addMeaning("To move faster; to increase in speed or velocity");
        accelerate.addMeaning("To cause to happen sooner; to speed up a process");
        accelerate.addMeaning("Physics: to change velocity; to undergo acceleration");
        manager.addWord(accelerate);

        // 66. Accent
        Word accent = new Word("accent", "Noun", "From Latin 'accentus'", "She speaks with an accent");
        accent.addMeaning("A distinctive pronunciation pattern characteristic of a region");
        accent.addMeaning("Emphasis or prominence given to a particular word or syllable");
        accent.addMeaning("A mark placed above a letter to indicate pronunciation");
        manager.addWord(accent);

        // 67. Accentuate
        Word accentuate = new Word("accentuate", "Verb", "From 'accent'", "The dress accentuates her figure");
        accentuate.addMeaning("To emphasize or make something more noticeable or prominent");
        accentuate.addMeaning("To mark with an accent; to stress a syllable");
        accentuate.addMeaning("To draw attention to; to highlight features");
        manager.addWord(accentuate);

        // 68. Accept
        Word accept = new Word("accept", "Verb", "From Latin 'acceptare'", "I accept your apology");
        accept.addMeaning("To receive or take something offered willingly");
        accept.addMeaning("To believe in or approve of something; to regard favorably");
        accept.addMeaning("To agree to endure or undergo something unpleasant");
        manager.addWord(accept);

        // 69. Acceptable
        Word acceptable = new Word("acceptable", "Adjective", "From 'accept'", "Your performance is acceptable");
        acceptable.addMeaning("Capable of being accepted; meeting a standard of adequacy");
        acceptable.addMeaning("Satisfactory or tolerable; adequate but not excellent");
        acceptable.addMeaning("Worthy of being received; suitable or appropriate");
        manager.addWord(acceptable);

        // 70. Acceptance
        Word acceptance = new Word("acceptance", "Noun", "From 'accept'", "His acceptance was unanimous");
        acceptance.addMeaning("The act of accepting something offered or presented");
        acceptance.addMeaning("Willingness to tolerate or consent to a particular situation");
        acceptance.addMeaning("General approval or assent; being accepted by society");
        manager.addWord(acceptance);

        // 71. Access
        Word access = new Word("access", "Noun", "From Latin 'accessus'", "I have access to the files");
        access.addMeaning("The means or ability to enter, approach, or make use of");
        access.addMeaning("A fit or outburst of emotion; a sudden occurrence");
        access.addMeaning("Computing: the act of retrieving or storing data");
        manager.addWord(access);

        // 72. Accessible
        Word accessible = new Word("accessible", "Adjective", "From 'access'", "The building is accessible");
        accessible.addMeaning("Able to be reached, entered, or used; providing access");
        accessible.addMeaning("Easy to understand or appreciate; not difficult");
        accessible.addMeaning("Obtainable or available for use or consideration");
        manager.addWord(accessible);

        // 73. Accession
        Word accession = new Word("accession", "Noun", "From Latin 'accessio'", "The accession of the new king");
        accession.addMeaning("The act of coming to office or power, especially for a monarch");
        accession.addMeaning("An increase or addition to something; an accretion");
        accession.addMeaning("An item added to a collection or library");
        manager.addWord(accession);

        // 74. Accessory
        Word accessory = new Word("accessory", "Noun", "From Latin 'accessorius'", "This scarf is an accessory");
        accessory.addMeaning("An object that adds to but is not essential to something");
        accessory.addMeaning("Legal term: a person who aids or abets a crime");
        accessory.addMeaning("An extra item that supplements a main product");
        manager.addWord(accessory);

        // 75. Accident
        Word accident = new Word("accident", "Noun", "From Latin 'accidens'", "The accident caused injuries");
        accident.addMeaning("An unexpected and undesirable event; an unplanned occurrence");
        accident.addMeaning("A collision of vehicles or other mishap");
        accident.addMeaning("Philosophy: a property or quality not essential to the being");
        manager.addWord(accident);

        // 76. Accidental
        Word accidental = new Word("accidental", "Adjective", "From 'accident'", "It was an accidental discovery");
        accidental.addMeaning("Happening by chance; not planned or intended");
        accidental.addMeaning("Music: a sign indicating a note not in the key signature");
        accidental.addMeaning("Not essential to the nature of something");
        manager.addWord(accidental);

        // 77. Acclaim
        Word acclaim = new Word("acclaim", "Verb", "From Latin 'acclamare'", "The crowd acclaimed the winner");
        acclaim.addMeaning("To applaud or praise someone enthusiastically and publicly");
        acclaim.addMeaning("To hail or welcome with acclamations of approval");
        acclaim.addMeaning("To greet with shouts of approval and celebration");
        manager.addWord(acclaim);

        // 78. Acclamation
        Word acclamation = new Word("acclamation", "Noun", "From 'acclaim'", "She won by acclamation");
        acclamation.addMeaning("Enthusiastic and general approval or applause");
        acclamation.addMeaning("Loud shouting of approval; cheers or acclaim");
        acclamation.addMeaning("Elective process where one is approved by acclaim");
        manager.addWord(acclamation);

        // 79. Acclimate
        Word acclimate = new Word("acclimate", "Verb", "From French 'acclimater'", "I'm acclimating to the new environment");
        acclimate.addMeaning("To adjust to a new climate or environment gradually");
        acclimate.addMeaning("To become accustomed to new conditions or circumstances");
        acclimate.addMeaning("To cause to become accustomed; to familiarize");
        manager.addWord(acclimate);

        // 80. Acclimatize
        Word acclimatize = new Word("acclimatize", "Verb", "From 'acclimate'", "The plants will acclimatize quickly");
        acclimatize.addMeaning("To become accustomed to a new climate or environment");
        acclimatize.addMeaning("To undergo physiological adaptation to new conditions");
        acclimatize.addMeaning("To cause to adapt; to accustom to new surroundings");
        manager.addWord(acclimatize);

        // 81. Accolade
        Word accolade = new Word("accolade", "Noun", "From French 'accolade'", "He received many accolades");
        accolade.addMeaning("An honor, privilege, or recognition awarded for achievement");
        accolade.addMeaning("Enthusiastic praise or approval; applause or acclaim");
        accolade.addMeaning("A ceremonial embrace or other gesture of welcome");
        manager.addWord(accolade);

        // 82. Accommodate
        Word accommodate = new Word("accommodate", "Verb", "From Latin 'accommodare'", "Can you accommodate guests?");
        accommodate.addMeaning("To provide lodging or enough space for someone");
        accommodate.addMeaning("To adapt or adjust to suit different needs or conditions");
        accommodate.addMeaning("To provide with something needed; to oblige or assist");
        manager.addWord(accommodate);

        // 83. Accommodating
        Word accommodating = new Word("accommodating", "Adjective", "From 'accommodate'", "He is very accommodating");
        accommodating.addMeaning("Ready or willing to help; obliging and cooperative");
        accommodating.addMeaning("Providing lodging or space; offering accommodation");
        accommodating.addMeaning("Adjustable or adaptable to various circumstances");
        manager.addWord(accommodating);

        // 84. Accommodation
        Word accommodation = new Word("accommodation", "Noun", "From 'accommodate'", "The hotel offers fine accommodation");
        accommodation.addMeaning("A place where someone can live or stay; lodging");
        accommodation.addMeaning("An adjustment or adaptation to suit specific needs");
        accommodation.addMeaning("An arrangement or agreement made as a compromise");
        manager.addWord(accommodation);

        // 85. Accompaniment
        Word accompaniment = new Word("accompaniment", "Noun", "From 'accompany'", "Music playing provides accompaniment");
        accompaniment.addMeaning("Music: instrumental music played while someone sings");
        accompaniment.addMeaning("Something that goes along with or supplements something");
        accompaniment.addMeaning("A subsidiary element that enhances the main feature");
        manager.addWord(accompaniment);

        // 86. Accompanist
        Word accompanist = new Word("accompanist", "Noun", "From 'accompany'", "The accompanist played the piano");
        accompanist.addMeaning("A musician who plays an accompaniment for another musician");
        accompanist.addMeaning("A person who provides instrumental support to singers");
        accompanist.addMeaning("One who performs supporting music to enhance a main performance");
        manager.addWord(accompanist);

        // 87. Accompany
        Word accompany = new Word("accompany", "Verb", "From Old French 'accompaignier'", "I will accompany you");
        accompany.addMeaning("To go somewhere with someone as a companion");
        accompany.addMeaning("To occur or exist at the same time as something");
        accompany.addMeaning("Music: to play an instrumental part supporting a singer");
        manager.addWord(accompany);

        // 88. Accomplice
        Word accomplice = new Word("accomplice", "Noun", "From Old French 'complice'", "He was an accomplice to the crime");
        accomplice.addMeaning("A person who helps commit a crime or does something wrong");
        accomplice.addMeaning("A partner in wrongdoing; a co-conspirator");
        accomplice.addMeaning("One who knowingly aids and abets another in a criminal act");
        manager.addWord(accomplice);

        // 89. Accomplish
        Word accomplish = new Word("accomplish", "Verb", "From Old French 'acomplir'", "I accomplished my goal");
        accomplish.addMeaning("To complete or finish something successfully; to achieve");
        accomplish.addMeaning("To carry out or perform an action or task successfully");
        accomplish.addMeaning("To fulfill or bring about something intended or desired");
        manager.addWord(accomplish);

        // 90. Accomplished
        Word accomplished = new Word("accomplished", "Adjective", "From 'accomplish'", "She is an accomplished musician");
        accomplished.addMeaning("Highly skilled or proficient in a particular art or activity");
        accomplished.addMeaning("Successfully brought to completion; finished");
        accomplished.addMeaning("Having social graces and refined manners; cultured");
        manager.addWord(accomplished);

        // 91. Accomplishment
        Word accomplishment = new Word("accomplishment", "Noun", "From 'accomplish'", "This is a great accomplishment");
        accomplishment.addMeaning("The completion of something; an achievement or attainment");
        accomplishment.addMeaning("A skill or ability developed through training and practice");
        accomplishment.addMeaning("A successful completion of a goal or task");
        manager.addWord(accomplishment);

        // 92. Accord
        Word accord = new Word("accord", "Noun", "From Old French 'acorder'", "They reached an accord");
        accord.addMeaning("An agreement or consensus between parties");
        accord.addMeaning("Harmony or conformity; agreement in opinion or action");
        accord.addMeaning("A voluntary or spontaneous impulse to act in harmony");
        manager.addWord(accord);

        // 93. Accordance
        Word accordance = new Word("accordance", "Noun", "From 'accord'", "In accordance with the rules");
        accordance.addMeaning("Conformity or agreement with something; harmony");
        accordance.addMeaning("The act of agreeing or consenting to something");
        accordance.addMeaning("Agreement or compliance with a law, rule, or standard");
        manager.addWord(accordance);

        // 94. Accordant
        Word accordant = new Word("accordant", "Adjective", "From 'accord'", "His views are accordant with mine");
        accordant.addMeaning("Agreeing; in harmony; consistent with something");
        accordant.addMeaning("Consonant or corresponding to something else");
        accordant.addMeaning("In accord or agreement; matching or compatible");
        manager.addWord(accordant);

        // 95. According
        Word according = new Word("according", "Preposition", "From 'accord'", "According to the report");
        according.addMeaning("As stated by or reported by someone; in the opinion of");
        according.addMeaning("In conformity or harmony with something");
        according.addMeaning("In proportion to; corresponding to the degree of");
        manager.addWord(according);

        // 96. Accordion
        Word accordion = new Word("accordion", "Noun", "From German 'Akkordeon'", "He played the accordion beautifully");
        accordion.addMeaning("A portable musical instrument with a keyboard and bellows");
        accordion.addMeaning("The accordion produces sound when air passes over reeds");
        accordion.addMeaning("An instrument commonly used in folk and classical music");
        manager.addWord(accordion);

        // 97. Accost
        Word accost = new Word("accost", "Verb", "From Old French 'acoster'", "He accosted the stranger");
        accost.addMeaning("To approach and address someone boldly or rudely");
        accost.addMeaning("To confront or converse with a person unexpectedly");
        accost.addMeaning("To greet or hail someone in a forward manner");
        manager.addWord(accost);

        // 98. Account
        Word account = new Word("account", "Noun", "From Old French 'acount'", "Check your bank account");
        account.addMeaning("A record or statement of financial transactions");
        account.addMeaning("A narrative or description of events; a report or story");
        account.addMeaning("Importance or consequence; consideration or notice");
        manager.addWord(account);

        // 99. Accountability
        Word accountability = new Word("accountability", "Noun", "From 'account'", "There is accountability for actions");
        accountability.addMeaning("The responsibility for one's actions; being answerable");
        accountability.addMeaning("The quality of being accountable; liability");
        accountability.addMeaning("The requirement to explain and justify one's decisions");
        manager.addWord(accountability);

        // 100. Accountant
        Word accountant = new Word("accountant", "Noun", "From 'account'", "The accountant reviewed the books");
        accountant.addMeaning("A professional who maintains and audits financial records");
        accountant.addMeaning("Someone skilled in accounting practices and procedures");
        accountant.addMeaning("A person responsible for managing financial accounts");
        manager.addWord(accountant);
    }
}

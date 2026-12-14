
package com.example.chiefs_card_oracle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chiefs_card_oracle.ui.theme.ChiefsCardOracleTheme
import kotlin.random.Random

// OUT TO SEA THEME

private val Background = Color(0xFF080F20)
private val Panel = Color(0xFF142440)
private val Accent = Color(0xFFD6B45C)
private val ButtonText = Color(0xFF080F20)
private val PrimaryText = Color(0xFFF1EBDD)
private val SecondaryText = Color(0xFFAAB9D0)

// ORACLE SECTIONS

private val oracleSections = listOf(
    "Scenario",
    "Location",
    "NPC",
    "World Events",
    "Discovery",
    "Environment"
)

// STANDARD PLAYING CARDS

private val ranks = listOf(
    "A", "2", "3", "4", "5", "6", "7",
    "8", "9", "10", "J", "Q", "K"
)

private val suits = listOf("♥", "♦", "♣", "♠")

// LOCATION PROMPTS

private val locationPrompts = mapOf(
    "A♥" to "New settlement",
    "2♥" to "Connected residences",
    "3♥" to "Community center",
    "4♥" to "Established neighborhood",
    "5♥" to "Divided community",
    "6♥" to "Gathering place",
    "7♥" to "Abandoned residence",
    "8♥" to "Busy marketplace",
    "9♥" to "Crowded district",
    "10♥" to "Major population center",
    "J♥" to "Traveler's lodging",
    "Q♥" to "Noble residence",
    "K♥" to "Seat of authority",

    "A♦" to "Remote outpost",
    "2♦" to "Connecting passage",
    "3♦" to "Commercial complex",
    "4♦" to "Fortified structure",
    "5♦" to "Damaged building",
    "6♦" to "Crossroads",
    "7♦" to "Hidden entrance",
    "8♦" to "Industrial facility",
    "9♦" to "Elaborate structure",
    "10♦" to "Major landmark",
    "J♦" to "Merchant's shop",
    "Q♦" to "Grand estate",
    "K♦" to "Government building",

    "A♣" to "Construction site",
    "2♣" to "Meeting place",
    "3♣" to "Training grounds",
    "4♣" to "Organized facility",
    "5♣" to "Contested territory",
    "6♣" to "Transportation hub",
    "7♣" to "Restricted facility",
    "8♣" to "Production center",
    "9♣" to "Active worksite",
    "10♣" to "Military installation",
    "J♣" to "Adventurer's camp",
    "Q♣" to "Command center",
    "K♣" to "Strategic stronghold",

    "A♠" to "Forgotten ruin",
    "2♠" to "Secret passage",
    "3♠" to "Underground chamber",
    "4♠" to "Sealed vault",
    "5♠" to "Collapsed structure",
    "6♠" to "Isolated sanctuary",
    "7♠" to "Hidden settlement",
    "8♠" to "Abandoned facility",
    "9♠" to "Forbidden grounds",
    "10♠" to "Ancient complex",
    "J♠" to "Smuggler's hideout",
    "Q♠" to "Hidden sanctuary",
    "K♠" to "Lost stronghold",

    "RED JOKER" to "Extraordinary location",
    "BLACK JOKER" to "Dangerous or inaccessible location"
)

// SCENARIO PROMPTS

private val scenarioPrompts = mapOf(
    "A♥" to "New acquaintance",
    "2♥" to "Personal connection",
    "3♥" to "Group gathering",
    "4♥" to "Social obligation",
    "5♥" to "Personal disagreement",
    "6♥" to "Reunion",
    "7♥" to "Hidden relationship",
    "8♥" to "Social interaction",
    "9♥" to "Emotional confrontation",
    "10♥" to "Community celebration",
    "J♥" to "Unexpected visitor",
    "Q♥" to "Influential personality",
    "K♥" to "Authority figure",

    "A♦" to "Valuable discovery",
    "2♦" to "Trade or exchange",
    "3♦" to "Shared resources",
    "4♦" to "Property dispute",
    "5♦" to "Lost possession",
    "6♦" to "Unexpected opportunity",
    "7♦" to "Hidden resource",
    "8♦" to "Business transaction",
    "9♦" to "Valuable acquisition",
    "10♦" to "Major investment",
    "J♦" to "Traveling merchant",
    "Q♦" to "Wealthy benefactor",
    "K♦" to "Powerful proprietor",

    "A♣" to "Sudden activity",
    "2♣" to "Disagreement",
    "3♣" to "Group undertaking",
    "4♣" to "Organized operation",
    "5♣" to "Physical confrontation",
    "6♣" to "Pursuit",
    "7♣" to "Sabotage",
    "8♣" to "Ongoing operation",
    "9♣" to "Escalating conflict",
    "10♣" to "Major undertaking",
    "J♣" to "Active participant",
    "Q♣" to "Tactical leader",
    "K♣" to "Commanding presence",

    "A♠" to "Mysterious occurrence",
    "2♠" to "Unusual encounter",
    "3♠" to "Hidden gathering",
    "4♠" to "Restricted area",
    "5♠" to "Unexpected disruption",
    "6♠" to "Disappearance",
    "7♠" to "Secret arrangement",
    "8♠" to "Strange activity",
    "9♠" to "Dangerous revelation",
    "10♠" to "Major upheaval",
    "J♠" to "Suspicious stranger",
    "Q♠" to "Hidden influence",
    "K♠" to "Shadowy authority",

    "RED JOKER" to "Extraordinary opportunity",
    "BLACK JOKER" to "Unexpected crisis"
)

// NPC PROMPTS

private val npcPrompts = mapOf(
    "A♥" to "Warm-hearted newcomer",
    "2♥" to "Close companion",
    "3♥" to "Member of a group",
    "4♥" to "Dependable traditionalist",
    "5♥" to "Argumentative rival",
    "6♥" to "Returning friend",
    "7♥" to "Estranged relative",
    "8♥" to "Sociable entertainer",
    "9♥" to "Emotionally conflicted individual",
    "10♥" to "Beloved community figure",
    "J♥" to "Curious young wanderer",
    "Q♥" to "Charismatic leader",
    "K♥" to "Respected authority",

    "A♦" to "Resourceful artisan",
    "2♦" to "Business partners",
    "3♦" to "Merchant with varied goods",
    "4♦" to "Property owner",
    "5♦" to "Indebted collector",
    "6♦" to "Traveling trader",
    "7♦" to "Keeper of a valuable item",
    "8♦" to "Skilled craftsperson",
    "9♦" to "Wealthy patron",
    "10♦" to "Influential financier",
    "J♦" to "Apprentice",
    "Q♦" to "Estate holder",
    "K♦" to "Powerful magnate",

    "A♣" to "Eager recruit",
    "2♣" to "Competing workers",
    "3♣" to "Coordinated team",
    "4♣" to "Disciplined guard",
    "5♣" to "Aggressive brawler",
    "6♣" to "Restless traveler",
    "7♣" to "Covert operative",
    "8♣" to "Tireless laborer",
    "9♣" to "Ambitious competitor",
    "10♣" to "Celebrated champion",
    "J♣" to "Bold adventurer",
    "Q♣" to "Tactical commander",
    "K♣" to "Formidable warlord",

    "A♠" to "Secretive newcomer",
    "2♠" to "Secret accomplices",
    "3♠" to "Faction insider",
    "4♠" to "Rigid traditionalist",
    "5♠" to "Disgraced exile",
    "6♠" to "Fugitive",
    "7♠" to "Deceptive informant",
    "8♠" to "Occult researcher",
    "9♠" to "Double agent",
    "10♠" to "Mastermind",
    "J♠" to "Mysterious wanderer",
    "Q♠" to "Manipulative schemer",
    "K♠" to "Hidden powerbroker",

    "RED JOKER" to "Extraordinary individual",
    "BLACK JOKER" to "Dangerous or unpredictable individual"
)

// WORLD EVENTS PROMPTS

private val worldEventsPrompts = mapOf(
    "A♥" to "New community tradition",
    "2♥" to "Alliance between communities",
    "3♥" to "Public celebration",
    "4♥" to "Cultural institution established",
    "5♥" to "Social unrest",
    "6♥" to "Mass migration",
    "7♥" to "Cultural secret revealed",
    "8♥" to "Public gathering",
    "9♥" to "Widespread social tension",
    "10♥" to "Regional festival",
    "J♥" to "Arrival of a notable visitor",
    "Q♥" to "Influential social movement",
    "K♥" to "Change in leadership",

    "A♦" to "Discovery of a valuable resource",
    "2♦" to "New trade agreement",
    "3♦" to "Expansion of commerce",
    "4♦" to "New taxation or regulation",
    "5♦" to "Resource shortage",
    "6♦" to "Opening of a trade route",
    "7♦" to "Hidden wealth uncovered",
    "8♦" to "Industrial expansion",
    "9♦" to "Economic prosperity",
    "10♦" to "Major commercial boom",
    "J♦" to "Arrival of a trade caravan",
    "Q♦" to "Powerful economic patronage",
    "K♦" to "Major shift in ownership",

    "A♣" to "Outbreak of violence",
    "2♣" to "Border dispute",
    "3♣" to "Formation of a militia",
    "4♣" to "Military mobilization",
    "5♣" to "Armed rebellion",
    "6♣" to "Troop movements",
    "7♣" to "Coordinated sabotage",
    "8♣" to "Large-scale construction",
    "9♣" to "Escalating warfare",
    "10♣" to "Major military campaign",
    "J♣" to "Rise of a resistance group",
    "Q♣" to "Military commander takes action",
    "K♣" to "Powerful faction asserts control",

    "A♠" to "Mysterious disappearance",
    "2♠" to "Secret political agreement",
    "3♠" to "Conspiracy uncovered",
    "4♠" to "Emergency restrictions imposed",
    "5♠" to "Political upheaval",
    "6♠" to "Sudden change of borders",
    "7♠" to "Hidden agenda exposed",
    "8♠" to "Unexplained phenomenon",
    "9♠" to "Dangerous secret revealed",
    "10♠" to "Collapse of an established order",
    "J♠" to "Rise of a mysterious faction",
    "Q♠" to "Shadowy influence spreads",
    "K♠" to "Regime change",

    "RED JOKER" to "Extraordinary world development",
    "BLACK JOKER" to "Major regional crisis"
)

// DISCOVERY PROMPTS

private val discoveryPrompts = mapOf(
    "A♥" to "A forgotten personal connection",
    "2♥" to "A hidden relationship",
    "3♥" to "A community secret",
    "4♥" to "A family history",
    "5♥" to "A betrayal",
    "6♥" to "A lost friend",
    "7♥" to "A concealed identity",
    "8♥" to "A private gathering",
    "9♥" to "A painful truth",
    "10♥" to "A shared legacy",
    "J♥" to "An unexpected ally",
    "Q♥" to "A powerful family connection",
    "K♥" to "The truth about a leader",

    "A♦" to "A valuable artifact",
    "2♦" to "A pair of matching objects",
    "3♦" to "A collection of valuables",
    "4♦" to "A hidden cache",
    "5♦" to "A damaged relic",
    "6♦" to "A lost possession",
    "7♦" to "A concealed treasure",
    "8♦" to "An unusual device",
    "9♦" to "A rare collectible",
    "10♦" to "A legendary treasure",
    "J♦" to "A mysterious map",
    "Q♦" to "An object of great value",
    "K♦" to "A priceless artifact",

    "A♣" to "The first piece of evidence",
    "2♣" to "Conflicting accounts",
    "3♣" to "A set of clues",
    "4♣" to "A carefully organized record",
    "5♣" to "Evidence of tampering",
    "6♣" to "A trail leading elsewhere",
    "7♣" to "A concealed clue",
    "8♣" to "An ongoing investigation",
    "9♣" to "A complicated chain of evidence",
    "10♣" to "A complete record of events",
    "J♣" to "A witness comes forward",
    "Q♣" to "An expert's findings",
    "K♣" to "Proof of a major operation",

    "A♠" to "A buried secret",
    "2♠" to "A hidden connection",
    "3♠" to "A secret organization",
    "4♠" to "A sealed document",
    "5♠" to "A concealed betrayal",
    "6♠" to "A forgotten history",
    "7♠" to "A dangerous secret",
    "8♠" to "An unexplained discovery",
    "9♠" to "A shocking revelation",
    "10♠" to "A world-changing truth",
    "J♠" to "An anonymous message",
    "Q♠" to "A hidden conspiracy",
    "K♠" to "The source of a great mystery",

    "RED JOKER" to "An extraordinary discovery",
    "BLACK JOKER" to "A dangerous revelation"
)

// ENVIRONMENT PROMPTS

private val environmentPrompts = mapOf(
    "A♥" to "A thriving natural habitat",
    "2♥" to "Two contrasting ecosystems",
    "3♥" to "A gathering of wildlife",
    "4♥" to "A stable natural environment",
    "5♥" to "Disturbed wildlife",
    "6♥" to "Seasonal migration",
    "7♥" to "A hidden nesting ground",
    "8♥" to "An unusually active ecosystem",
    "9♥" to "An overpopulated habitat",
    "10♥" to "A flourishing wilderness",
    "J♥" to "An unusual animal encounter",
    "Q♥" to "A dominant predator",
    "K♥" to "An ancient living presence",

    "A♦" to "A newly formed landscape",
    "2♦" to "A narrow mountain pass",
    "3♦" to "A network of natural formations",
    "4♦" to "A sheltered valley",
    "5♦" to "Eroded terrain",
    "6♦" to "A winding river",
    "7♦" to "A concealed cavern",
    "8♦" to "A dense forest",
    "9♦" to "A rugged mountain range",
    "10♦" to "An expansive wasteland",
    "J♦" to "A sudden weather front",
    "Q♦" to "A severe storm system",
    "K♦" to "An imposing natural landmark",

    "A♣" to "A sudden natural disturbance",
    "2♣" to "Colliding weather systems",
    "3♣" to "A series of tremors",
    "4♣" to "A recurring environmental cycle",
    "5♣" to "A landslide",
    "6♣" to "Rapidly rising water",
    "7♣" to "A concealed environmental hazard",
    "8♣" to "Volcanic activity",
    "9♣" to "A spreading wildfire",
    "10♣" to "A catastrophic natural disaster",
    "J♣" to "A dangerous creature on the move",
    "Q♣" to "A powerful storm approaching",
    "K♣" to "A massive geological event",

    "A♠" to "An unnatural silence",
    "2♠" to "A strange atmospheric divide",
    "3♠" to "An area of unnatural growth",
    "4♠" to "A frozen landscape",
    "5♠" to "A blighted region",
    "6♠" to "A shifting landscape",
    "7♠" to "A mysterious fog",
    "8♠" to "An unexplained environmental anomaly",
    "9♠" to "A spreading corruption",
    "10♠" to "A region transformed beyond recognition",
    "J♠" to "An unnatural presence",
    "Q♠" to "A supernatural weather phenomenon",
    "K♠" to "An ancient environmental force",

    "RED JOKER" to "An extraordinary natural phenomenon",
    "BLACK JOKER" to "A catastrophic environmental anomaly"
)

// DRAW HISTORY ENTRY

private data class DrawEntry(
    val section: String,
    val card: String,
    val prompt: String
)

// MAIN ACTIVITY

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ChiefsCardOracleTheme {
                OracleScreen()
            }
        }
    }
}

// ORACLE SCREEN

@Composable
fun OracleScreen() {

    var selectedSection by remember { mutableStateOf("Scenario") }
    var dropdownExpanded by remember { mutableStateOf(false) }
    var showCredits by remember { mutableStateOf(false) }

    var currentCard by remember { mutableStateOf("—") }
    var currentPrompt by remember {
        mutableStateOf("Tap DRAW CARD to begin.")
    }

    var history by remember {
        mutableStateOf(listOf<DrawEntry>())
    }

    // DRAW A CARD

    fun drawCard() {

        val draw = Random.nextInt(54)

        val card: String
        val prompt: String

        val prompts: Map<String, String> = when (selectedSection) {
            "Scenario" -> scenarioPrompts
            "Location" -> locationPrompts
            "NPC" -> npcPrompts
            "World Events" -> worldEventsPrompts
            "Discovery" -> discoveryPrompts
            "Environment" -> environmentPrompts
            else -> emptyMap()
        }

        when (draw) {

            52 -> {
                card = "RED JOKER"
                prompt = prompts[card] ?: "Prompt unavailable"
            }

            53 -> {
                card = "BLACK JOKER"
                prompt = prompts[card] ?: "Prompt unavailable"
            }

            else -> {
                val rank = ranks[draw / 4]
                val suit = suits[draw % 4]

                card = "$rank$suit"
                prompt = prompts[card] ?: "Prompt unavailable"
            }
        }

        currentCard = card
        currentPrompt = prompt

        val entry = DrawEntry(
            section = selectedSection,
            card = card,
            prompt = prompt
        )

        history = (listOf(entry) + history).take(4)
    }

    if (showCredits) {

        CreditsScreen(
            onBack = { showCredits = false }
        )

    } else {

        // MAIN LAYOUT

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 24.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // CREDITS LINK — UPPER RIGHT

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {

                Text(
                    text = "CREDITS",
                    color = Accent,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable {
                        showCredits = true
                    }
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // TITLE

            Text(
                text = "THE CARD ORACLE",
                color = PrimaryText,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Solo TTRPG Prompt Generator",
                color = SecondaryText,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // SECTION DROPDOWN

            Box(modifier = Modifier.fillMaxWidth()) {

                OutlinedButton(
                    onClick = { dropdownExpanded = true },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = PrimaryText
                    ),
                    shape = RoundedCornerShape(10.dp)
                ) {

                    Text(
                        text = selectedSection,
                        modifier = Modifier.weight(1f),
                        fontSize = 16.sp
                    )

                    Text(
                        text = "▼",
                        color = SecondaryText
                    )
                }

                DropdownMenu(
                    expanded = dropdownExpanded,
                    onDismissRequest = {
                        dropdownExpanded = false
                    },
                    modifier = Modifier.background(Panel)
                ) {

                    oracleSections.forEach { section ->

                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = section,
                                    color = PrimaryText
                                )
                            },

                            onClick = {
                                selectedSection = section
                                dropdownExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // CURRENT RESULT

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Panel
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),

                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = currentCard,
                        color = PrimaryText,
                        fontSize = 38.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    HorizontalDivider(
                        color = Accent.copy(alpha = 0.5f)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = currentPrompt,
                        color = PrimaryText,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // DRAW BUTTON

            Button(
                onClick = { drawCard() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),

                shape = RoundedCornerShape(10.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Accent,
                    contentColor = ButtonText
                )
            ) {

                Text(
                    text = "DRAW CARD",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            HorizontalDivider(color = Panel)

            Spacer(modifier = Modifier.height(18.dp))

            // RECENT DRAWS

            Text(
                text = "RECENT DRAWS",
                color = PrimaryText,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (history.isEmpty()) {

                Text(
                    text = "No draws yet.",
                    color = SecondaryText,
                    fontSize = 14.sp,
                    modifier = Modifier
                        .align(Alignment.Start)
                        .padding(vertical = 8.dp)
                )

            } else {

                history.forEach { entry ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp),

                        shape = RoundedCornerShape(10.dp),

                        colors = CardDefaults.cardColors(
                            containerColor = Panel
                        )
                    ) {

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),

                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                text = entry.card,
                                color = PrimaryText,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(100.dp)
                            )

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {

                                Text(
                                    text = entry.prompt,
                                    color = PrimaryText,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium
                                )

                                Text(
                                    text = entry.section,
                                    color = SecondaryText,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// CREDITS SCREEN

@Composable
fun CreditsScreen(
    onBack: () -> Unit
) {

    val uriHandler = LocalUriHandler.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "CREDITS",
            color = Accent,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "The Card Oracle",
            color = PrimaryText,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "v0.1",
            color = SecondaryText,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Created by ChiefREH",
            color = PrimaryText,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Built with AI tools",
            color = SecondaryText,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "GitHub",
            color = Accent,
            fontSize = 16.sp,
            modifier = Modifier.clickable {
                uriHandler.openUri("https://github.com/ChiefREH")
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "YouTube",
            color = Accent,
            fontSize = 16.sp,
            modifier = Modifier.clickable {
                uriHandler.openUri("https://www.youtube.com/@ChiefREH")
            }
        )

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "A playing-card oracle for solo tabletop adventures.",
            color = SecondaryText,
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "© 2026 ChiefREH",
            color = SecondaryText,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = onBack,

            colors = ButtonDefaults.buttonColors(
                containerColor = Accent,
                contentColor = ButtonText
            ),

            shape = RoundedCornerShape(12.dp),

            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {

            Text(
                text = "BACK",
                fontWeight = FontWeight.Bold
            )
        }
    }
}

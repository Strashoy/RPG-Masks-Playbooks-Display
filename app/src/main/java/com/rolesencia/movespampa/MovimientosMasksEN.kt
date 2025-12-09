package com.rolesencia.movespampa

import android.R.string.no
import android.service.autofill.Validators.or
import androidx.compose.ui.input.key.Key.Companion.I

object MovimientosMasksEN {

    val TheBeacon = listOf(

        MovesMasks("The Beacon","Straight. Up. Creepin’.","When you scope out a person or place, roll *+ Mundane*. On a 10+, ask two. On a 7-9, ask one.\n- what’s my best way in/out?\n- what happened here recently?\n- what here is worth grabbing?\n- who or what here is not what they seem?\n- whose place is this?\nOn a miss, you find yourself in over your head. The GM will tell you why this is a bad spot."),
        MovesMasks("The Beacon","No powers and not nearly enough training","You’re always picking up new gear to keep yourself in the game. Whenever you pick up a new piece of gear, you can write it in as a new ability if this line is empty.\n_______________________________\nThe first time you use each piece of gear to directly engage a threat, unleash your powers, or defend someone, you can roll + Mundane instead of the normal Label."),
        MovesMasks("The Beacon","Won’t let you down","When you help a teammate, you can spend 2 out of the Team pool to add +2 to their roll."),
        MovesMasks("The Beacon","Pretty much a superhero","When you bring up your superhero name to someone important (your call) for the first time, roll *+ Savior*. On a hit, they’ve heard of you; say which of your exploits they’ve heard about and which Label they think applies. On a 7-9, the GM will tell you something else they’ve heard, and pick a second Label they assign to you. On a miss, they don’t take you seriously or mistrust you moving forward."),
        MovesMasks("The Beacon","C’mon, Lucky","You have a pet of some kind, a smaller companion that helps you out. Detail it. Choose *three basic moves* and tell the GM how it helps you with those moves. Whenever your pet could help you, take +1 to that move. If your pet ever gets hurt, treat it as *taking a powerful blow.*"),
        MovesMasks("The Beacon","Suck it, Domitian","When you stand strong while dramatically under fire, roll *+ Savior* instead of +Danger to directly engage a threat.")
    )
    val TheBull = listOf(
        MovesMasks("The Bull","Thick and thin skinned", "Whenever you have Angry marked, take +1 ongoing to *unleash your powers*."),
        MovesMasks("The Bull","You’ve got a head you don’t need","When you *provoke someone with obvious threats and shows of force*, roll *+ Danger* instead of + Superior."),
        MovesMasks("The Bull","Punch everyone","Whenever you charge into a fight without hedging your bets, you can shift your Danger up and any other Label down."),
        MovesMasks("The Bull","There when it matters","When you *defend someone*, on a hit you can hold 1 instead of choosing one from the list. Spend your hold when they are in danger later to arrive on the scene ready to help."),
        MovesMasks("The Bull","In a china shop","When you *directly engage a threat*, you can cause significant collateral damage to your environment to choose an additional option, even on a miss."),
        MovesMasks("The Bull","Physics? What physics?","When you *unleash your powers to barrel through an insurmountable barrier*, roll *+ Danger* instead of + Freak.")
    )

    val TheDelinquent = listOf(
        MovesMasks("The Delinquent","Mary Contrary", "When someone tries to *pierce your mask, comfort or support you, or provoke you,* you can interfere. Roll + Superior. On a hit, they take a -2 on their roll. On a 10+, you also take Influence over them or clear a condition. On a miss, they get a 10+ no matter what they rolled and you mark a condition of their choice."),
        MovesMasks("The Delinquent","I don’t care what you think!","Whenever you reject others’ Influence, add +2 to your roll."),
        MovesMasks("The Delinquent","Team? What team?","When you use Team selfishly, clear a condition or mark potential. The first time in a session that you use Team to help a teammate, take +1 forward."),
        MovesMasks("The Delinquent","Criminal mind","When you *assess the situation*, you can always ask one of the following questions, even on a miss:\n- what here is useful or valuable to me?\n- how could I best infuriate or provoke ____________?\n- what’s the best way in/way past?"),
        MovesMasks("The Delinquent","Troublemaker","When you help a teammate through destructive, criminal, or rule-breaking actions, you can give them a +2 instead of a +1 when you spend a Team from the pool."),
        MovesMasks("The Delinquent","Are you watching closely?","When you mislead, distract, or trick someone, roll + Superior. On a hit, they are fooled, at least for a moment. On a 10+, choose three. On a 7-9, choose two.\n- you get an opportunity\n- you expose a weakness or flaw\n- you confuse them for some time\n- you avoid further entanglement\nOn a miss, you’re hopelessly embroiled in it and under pressure; mark a condition.")
    )
    val TheDoomed = listOf(
        MovesMasks("The Doomed","Dark Visions","Mark your doom track to have a vision about the situation at hand. After the vision, ask the GM a question; they will answer it honestly."),
        MovesMasks("The Doomed","Infinite Powers","Mark your doom track to use an ability from any playbook, one time."),
        MovesMasks("The Doomed","Portal","Mark your doom track to appear in a scene with anyone you want."),
        MovesMasks("The Doomed","Burning Bright","Mark your doom track to ignore one of the GM’s stated requirements when you call upon the resources of your sanctuary."),
        MovesMasks("The Doomed","Bolstered","Mark your doom track to use an Adult Move one time."),
        MovesMasks("The Doomed","Your doom arrives","Confront it and perish.")
    )

    val TheJanus = listOf(
        MovesMasks("The Janus","The Mask","You wear a mask and hide your real identity. Choose what Label you try to embody while wearing your mask:\n❑ Freak ❑ Danger ❑ Savior ❑ Superior\nOnce per session, you can affirm either your heroic or secret identity to switch your Mundane with your mask’s Label. When you reveal your secret identity to someone who didn’t know it already, mark potential."),
        MovesMasks("The Janus","Game face","When you commit yourself to save someone or defeat a terrible enemy, mark a condition and take +1 ongoing to all rolls in direct pursuit of that goal. At the end of any scene in which you don’t make progress towards that goal, mark a condition. When you fulfill your goal, mark potential." ),
        MovesMasks("The Janus","I am what you see","When you spend time talking to someone about your identity, you can ask them which Label they want to impose on you; their player will tell you honestly. If you accept what they tell you, take +1 forward and either mark potential or clear a condition."),
        MovesMasks("The Janus","Mild-mannered","When you try to use your civilian identity to deceive, trick, or slip past someone, roll + Mundane. On a hit they buy your facade. On a 7-9, choose one:\n- you’re still under observation\n- you leave something incriminating behind\n- you’re forced to make a fool of yourself to sell it\nOn a miss, one of your civilian obligations rears its ugly head."),
        MovesMasks("The Janus","I’ll save you!",  "You’re willing to pay high costs to keep your loved ones safe. Reveal your secret identity to someone watching or mark a condition to defend a loved one as if you rolled a 12+."),
        MovesMasks("The Janus","Dangerous web", "When you reveal a trap you’ve left for someone using your powers, roll + your mask’s Label. On a hit, your opponent trips into it, and you get an opening or opportunity against them. On a 10+, take +1 forward to pursuing it. On a miss, the trap inadvertently leads to a dangerous escalation.")
    )
    val TheLegacy = listOf(
        MovesMasks("The Legacy","Fight the good fight", "When you *pull your punches while directly engaging a threat*, you can roll *+ Savior* instead of + Danger. If you do, you cannot choose to impress, surprise, or frighten your foe."),
        MovesMasks("The Legacy","I know what I am","Once per scene, when you *defend a teammate* you can shift Savior up and another Label down in addition to any other benefits from the move, even on a miss. If you do, add 1 Team to the pool."),
        MovesMasks("The Legacy","Words of the past","When you seek the guidance of one of your elders or a member of your legacy, tell them a problem you face, and ask them a question about the problem. They will answer it honestly, and tell you what to do. Take +1 ongoing if you listen. If you go your own way, mark potential."),
        MovesMasks("The Legacy","The legacy matters","When you take Influence over someone from your legacy (or give them Influence over you), mark potential and take +1 forward. When someone from your legacy causes your Labels to shift, mark potential and take +1 forward."),
        MovesMasks("The Legacy","Never give up, never surrender","When you take a powerful blow from someone with far greater power than you, use this move instead of the basic move. Roll + Savior. On a hit, you stand strong and choose one. On a 7-9, mark a condition.\n- you get an opportunity or opening against your attacker\n- you rally from the hit, and it inspires the team; add 1 Team to the pool\n- you keep your attacker’s attention\nOn a miss, you go down hard but leave your opponent off balance and vulnerable."),
        MovesMasks("The Legacy","Symbol of authority","When you give an NPC an order based on authority they recognize, roll + Savior. On a hit, they choose one:\n- do what you say\n- get out of your way\n- attack you at a disadvantage\n- freeze\nOn a 10+, you also take +1 forward against them. On a miss, they do as they please and you take -1 forward against them.")
    )
    val TheNova = listOf(
        MovesMasks("The Nova","Reality storm", "You channel a destructive burst with your powers. Spend 1 burn to directly engage a threat using your powers, rolling + Freak instead of + Danger. If you do, you will cause unwanted collateral damage unless you spend another burn."),
        MovesMasks("The Nova","Shielding", "You call up a fast protective field to stop a danger. Spend 1 burn to defend someone else from an immediate threat, rolling + Freak instead of + Savior."),
        MovesMasks("The Nova","Constructs", "Spend 1 burn to create any object with your powers, up to the size of a person. Spend an additional burn to animate it independently of yourself. The construct dissolves at the end of the scene."),
        MovesMasks("The Nova","Moat", "Spend 1 burn to create a barrier that will hold back threats as long as you keep your attention on it. The GM may call for you to spend another burn if the barrier is threatened by particularly powerful enemies."),
        MovesMasks("The Nova","Worship", "You put out a tremendous display of your might. Spend 1 burn to awe an audience into silence, respect, and attention when you unleash your powers."),
        MovesMasks("The Nova","Move", "Spend 1 burn to move to any place you choose within the scene, breaking through or slipping past any barriers or restraints in your way. Spend a second burn to move to any place you’ve previously been."),
        MovesMasks("The Nova","Boost","Spend 1 burn to supercharge a teammate’s efforts with your powers, giving them a +1 bonus to their roll as if you had spent Team from the pool."),
        MovesMasks("The Nova","Overcharge", "You channel the full capacity of your incredible powers to overcome an obstacle, reshape your environment, or extend your senses. Spend 2 burn to take a 10+ when you unleash your powers."),
        MovesMasks("The Nova","Elemental awareness", "Spend 1 burn and mark a condition to open your mind up to the world around you with your powers. You can ask any one question about the world around you, and the GM will answer honestly."),
        MovesMasks("The Nova","Snatch", "Spend 1 burn to use your powers to seize any one object up to the size of a person from someone within view.")
    )

    val TheOutsider = listOf(
        MovesMasks("The Outsider","Belong in two worlds","You have the resources that come with your station. Whenever you contact your people, roll + Superior. On a 10+, hold 3. On a 7-9, hold 2. On a miss, hold 1, but your people make an uncomfortable demand of you. Spend your hold 1 for 1 to:\n- receive a useful piece of alien technology that will allow you to use any ability from another playbook once (choose the ability when you spend the hold)\n- consult your people’s knowledge to ask the GM a question about the current situation\n- clear a condition through the comfort of contact with your home"),
        MovesMasks("The Outsider","Alien tech","When you alter a human device with your alien technology, roll *+ Freak*. On a hit, you create a device that can do something impossible once and then fizzle. When you roll a 10+, choose one:\n- it works exceptionally well\n- you get an additional use out of it\nOn a miss, the device works, but it has a completely unintended side effect that the GM will reveal when you use it."),
        MovesMasks("The Outsider","Alien ways","Whenever you openly disregard or undermine an important Earth custom in favor of one of your own people’s customs, shift Superior up and any other Label down."),
        MovesMasks("The Outsider","Kirby-craft",  "You have a vehicle, something from your home. Detail its look, and choose two strengths and two weaknesses. When you are flying your ship, you can use it to *unleash your powers, directly engage a threat, or defend someone* using *Superior*.\n*Strengths:* Fast & maneuverable, chameleon plating, powerful weaponry, regenerating, dimension-shifting, size-shifting, telepathic\n*Weaknesses:* Bizarre fuel source, susceptible to _______, easily detectable, slow and clumsy, unarmed, difficult to repair"),
        MovesMasks("The Outsider","The best of them","When you *comfort or support someone* by telling them how they exemplify the best parts of Earth, roll + Freak instead of + Mundane."),
        MovesMasks("The Outsider","Not so different after all", "When you talk about your home, roll + Freak. On a 10+, choose two. On a 7-9, choose one. During the conversation, you:\n- confess a flaw of your home; add 1 Team to the pool\n- mislead them about your home; take Influence over them\n- describe the glories of your home; clear a condition\nOn a miss, you inadvertently reveal more about yourself than you planned; tell them a secret or vulnerability you haven’t shared with Earthlings before now.")
    )
    val TheProtege = listOf(
        MovesMasks("The Protégé","Been reading the files","You’ve learned about the superhuman world through your mentor’s resources. When you first encounter an important superpowered phenomenon (your call), roll + Superior. On a hit, tell the team one important detail you’ve learned from your studies. The GM will tell you what, if anything, seems different from what you remember. On a 10+, ask the GM a follow-up question; they will answer it honestly. On a miss, the situation is well outside your base of knowledge; the GM will tell you why."),
        MovesMasks("The Protégé","Captain", "When *you enter battle as a team*, add an extra Team to the pool and carry +1 forward if you are the leader."),
        MovesMasks("The Protégé","Venting frustration","When you *directly engage while you are Angry*, you can roll + the Label your mentor denies and clear Angry."),
        MovesMasks("The Protégé","Fireside chat", "When you seek advice from your mentor, roll + the Label they embody. On a hit they will tell you what to do. On a 10+, mark potential if you follow their advice, and take +1 ongoing to follow through. On a 7-9, you get +1 forward to see it through if you do it their way. On a miss, they don’t have time for you because something big has gone down; mark a condition, GM’s choice."),
        MovesMasks("The Protégé","Be mindful of your surroundings","When you *assess the situation before entering into a fight*, you may ask one additional question, even on a miss."),
        MovesMasks("The Protégé","Heroic tradition",  "When you give someone the advice that you think your mentor would give, you can roll + the Label your mentor embodies to comfort or support someone, instead of rolling + Mundane.")
    )
    val TheTransformed = listOf(
        MovesMasks("The Transformed","I am not my body","When you take a powerful physical blow, you may roll as if you had two fewer conditions marked. If you do, on a 10+ you must choose to lose control of yourself in a terrible way."),
        MovesMasks("The Transformed","Not human enough","When you directly engage a threat in a terrifying fashion, mark a condition to choose an additional option, even on a miss."),
        MovesMasks("The Transformed","Unstoppable","When you smash your way through scenery to get to or away from something, roll + Danger. On a hit, the world breaks before you, and you get what you want. On a 7-9, choose one: mark a condition, leave something behind, or take something with you. On a miss, you smash through, but leave devastation in your wake or wind up somewhere worse, GM’s choice."),
        MovesMasks("The Transformed","Coming for you","When you mark a condition, take +1 forward against the person you most blame for causing it."),
        MovesMasks("The Transformed","Wish I could be","When you comfort or support someone, if you tell them what you most envy about them, you can roll + Freak instead of + Mundane."),
        MovesMasks("The Transformed","Be the monster","When you frighten, intimidate, or cow others with your monstrous form, roll + Freak. On a hit, they are thrown off and make themselves vulnerable to you, or they flee. On a 10+, choose one. On a 7-9, choose two.\n- you frighten others you had not intended to scare\n- you hurt someone or break something you shouldn’t have\n- you feel like more of a monster afterward; mark a condition (GM’s choice)\nOn a miss, they react with violence, hatred, and paranoia, and you suffer the brunt of it.")
    )
    val TheBrain = listOf(
        MovesMasks("The Brain","Above the fray","When you enter battle as a Team against a dangerous foe, if you have Influence over the leader and provide tactical input, add 1 Team to the pool. When you contradict the leader during the battle, you may return Influence over the leader to add an additional 1 Team to the pool."),
        MovesMasks("The Brain","Mission debrief","During a debrief, when you downplay your role in helping a teammate during the mission, mark potential and shift Superior down and any other Label up. When you exaggerate your role in helping a teammate during the mission, clear a condition and either give them Influence or lose Influence over them."),
        MovesMasks("The Brain","Logical angle","When you comfort or support someone by rationally pointing out their mistakes so they can do better next time, roll + Superior instead of + Mundane. If they do not open up to you, mark a condition."),
        MovesMasks("The Brain","Scientific insight","You have achieved mastery over a field of science and technology. Name it: __________________________________ Whenever you assess the situation and your field of study is directly relevant, you may ask a single follow-up question."),
        MovesMasks("The Brain","Always prepared","When you have a chance to restock your supplies, hold up to 2-gadgets. When you unleash your powers by producing a brand new minor invention or gadget from your supply, spend 1-gadget and roll + Superior. When you reach 0-gadgets, mark a condition."),
        MovesMasks("The Brain","Tactical genius","When you point out the obvious flaw in a known foe’s plan, roll + Savior. On a hit, you’re right, and another teammate (your choice) can take advantage; they get +1 ongoing to act on your information. On a 7-9, pick one:\n- You missed something important. The GM will tell you what.\n- You look like a showoff. Your chosen teammate takes Influence over you, and you lose Influence over them.\n- You make your teammates feel like little more than pawns. Your chosen teammate marks a condition.\nOn a miss, you’ve played into your enemy’s hands; watch the trap spring.")
    )

    val TheSoldier = listOf(
        MovesMasks("The Soldier","Before we get started","When you have time to closely observe your opposition before a fight, roll + Savior. On a 10+, hold 3. On a 7-9, hold 2. On a miss, hold 1 and mark a condition. During the fight, you can spend your hold to name a character you observed and redirect their attack to another character or nowhere—into a wall or the sky.\n- ...cross a distance between them and you.\n- ...stun them, close up or from a distance.\n- ...ignore all harm from one of their attacks.\n- ...escape any bindings or impediments they attempt to place on you."),
        MovesMasks("The Soldier","No, you move","When you demand that an NPC live up to a higher moral code, roll + Savior. On a hit, they have to meet your standard or mark a Condition. On a 10+, take Influence over them as well. On a miss, they reveal that the conflict in question is more complicated than it seems; give them Influence over you."),
        MovesMasks("The Soldier","I can do this all day","When something causes you to remove yourself from a fight, you can shift Savior down (and another Label up) instead. If shifting Savior down would move it below -2, you have to leave the fight instead of shifting Labels."),
        MovesMasks("The Soldier","It kinda feels personal","When you discover that someone has misled you or betrayed your cause, mark a condition to take +1 ongoing against them until they are brought to justice."),
        MovesMasks("The Soldier","Mission first", "When you secure a valuable resource by defeating a powerful foe, you can shift your Savior up and any other Label down. If you (and your team) managed to avoid causing any collateral damage, clear a condition as well."),
        MovesMasks("The Soldier","More than a shield","When you *directly engage a threat by heading directly into danger without regard for your own safety*, roll with Savior instead of Danger. On a miss, your focused attack leaves someone in grave danger; the GM will tell you what it takes to keep them safe."),
        MovesMasks("The Soldier","Invoke your authority","When you invoke your authority over civilians, Halcyon City personnel, or A.E.G.I.S. staff, roll + Soldier. On a hit, your words carry weight. On a 7-9, someone will push back against your instructions or orders...sooner rather than later. On a miss, your attempts to control the situation create an opportunity for your enemies within A.E.G.I.S. to act against you."),
        MovesMasks("The Soldier","Ask A.E.G.I.S. for additional resources","When you ask A.E.G.I.S. for additional resources, equipment, or information during a mission, roll + Soldier. On a hit, they’ll resupply you as best they can. On a 10+, the resources are highly classified or experimental; take +1 ongoing to deploying them throughout the mission. On a miss, [the GM determines the consequence]")
    )
    val TheHarbinger = listOf(
        MovesMasks("The Harbinger","Stick to the mission","When you *defend someone or something critically important to the future (tell us why)*, you may mark a condition to shift down one Label and shift up Savior before the roll. If you do, you cannot choose the option ‘clear a condition’ for the defend move."),
        MovesMasks("The Harbinger","Tomorrow’s golden promise","When you *comfort or support someone with tales of what you think their future will be*, you may roll + Savior instead of + Mundane. Mark a condition unless you are confident the stories are true."),
        MovesMasks("The Harbinger","Applied history","When you *pierce the mask of someone you believe will shape the future*, roll + Savior instead of + Mundane."),
        MovesMasks("The Harbinger","You haven’t learned you can do that yet","When you tell a teammate about a new, never-before-performed trick that they’ve never considered, spend a Team from the pool to allow them to unleash their powers, directly engage a threat, or defend someone using your Superior as if it was their Label. Any costs or complications from their move affect you, as well."),
        MovesMasks("The Harbinger","I learned the solution in grade school","When you *unleash your powers to extend your senses or overcome an intellectual obstacle*, you may roll *+ Superior* instead of + Freak."),
        MovesMasks("The Harbinger","21st century studies","When you *assess the situation*, you may always ask “what does the future know about this moment?”, even on a miss. You take +1 ongoing to act on the answers."),
        MovesMasks("The Harbinger","Connecting the Dots","When you push yourself to remember the version of someone that exists in your future, mark a condition and roll + Memories. On a hit, you connect who they are now to who they are in the future; choose the role that they fulfill in the future, and the GM will tell you about their future self. On a 10+, ask a follow-up question. On a miss, they’re not at all who you thought they would be; the GM will choose their role, or tell you that as far as you know, they don’t exist in the future.")
    )
    val TheNomad = listOf(
        MovesMasks("The Nomad","No good at being a kid","When you clear a condition, you can shift Labels, your choice."),
        MovesMasks("The Nomad","Watched C-beams glitter","When you make a claim about a strange situation or phenomenon based on your experience, roll + Freak. On a hit, you were right; the GM will tell you what opportunity your knowledge grants to you. On a 7-9, your claim is incomplete, flawed, or tangential; the GM will tell you how. On a miss, your experiences are incomplete; the GM will tell you what mistake your flawed understanding leads you to make."),
        MovesMasks("The Nomad","I hate calling the cavalry", "When you call the allies you made beyond this world to ask them for help, mark a condition and roll + Superior. On a hit, someone shows up to lend you a hand. On a 7-9, they’re dragging their own problems. On a miss, your call reaches someone you wish it hadn’t."),
        MovesMasks("The Nomad","The littlest space bandit","When you *directly engage a threat that underestimates you*, roll + Superior instead of + Danger."),
        MovesMasks("The Nomad","Out of this world","When you plug into the cosmic aether and tune out of this world, roll + Freak. On a hit, you come to a new, interesting insight about your current problems and situation; the GM will tell you what. On a 10+, you can also shift your own Labels according to match your new understanding. On a miss, you realize something dangerous or terrible; the GM will tell you what, and shift your Labels accordingly."),
        MovesMasks("The Nomad","Sharpened eyes","When you *assess the situation*, you may always ask one of the following questions, even on a miss:\n- What’s my best way out/way in/way past?\n- What here would be handy to grab?\n- Who here is susceptible to my words?")
    )
    val TheScion = listOf(
        MovesMasks("The Scion","I’ll show them","When you *defend someone who doesn’t believe in you*, you can always take Influence over them, even on a miss."),
        MovesMasks("The Scion","Changed sides","When you mislead or trick an enemy by pretending to be on their side, roll + Danger. On a hit, they buy your charade for now. On a 7-9, choose 1. On a 10+, choose 2.\n- You avoid having to provide concrete evidence\n- You create an opportunity\n- You expose a weakness or flaw\nOn a miss, someone else watching comes to the worst possible conclusion and acts on it."),
        MovesMasks("The Scion","They don’t deserve forgiveness","When you accuse an enemy of being irredeemable, you can mark two conditions to take Influence over you away from them. When you directly engage someone who has no Influence over you, you can always choose 1 additional option, even on a miss."),
        MovesMasks("The Scion","Moldable","When you pierce the mask of someone whose respect you crave, you can always ask “How could I gain Influence over you?”, even on a miss. Take +1 ongoing to acting on the answer."),
        MovesMasks("The Scion","All the best stuff","You’ve compiled access to caches of equipment and weaponry other supers have hidden in the city. When you access a cache, say whose cache it is. If it’s a hero’s, roll + Savior. If it’s a villain’s, roll + Danger. On a hit, you find a tool or intel useful to your situation; the GM will detail. On a 7-9, you leave evidence that you’ve been here. On a miss, you tripped an alarm and they’re coming; prepare to explain yourself."),
        MovesMasks("The Scion","White lies","When you comfort or support someone by telling them lies they want to hear, roll + Savior instead of + Mundane. On a hit, if they open up to you, take Influence over them."),
        MovesMasks("The Scion","Respect (Seek out characters)",  "When you seek out one of the characters named above, roll + Savior. On a hit, you track them down. On a 7-9, they’re juggling their own problems, and may not have time for you. On a miss, when you find them, the situation is dire; the GM will tell you how.")
    )
    val TheReformed = listOf(
        MovesMasks("The Reformed","What the hell, hero","When you call out an injustice that a hero has perpetrated, roll + Danger. On a hit, take Influence over them. On a 7-9, choose one. On a 10+, choose two.\n- You get them to admit their wrongdoing\n- You win over an onlooker; take Influence over them\n- You don’t turn their attention and anger onto yourself\nOn a miss, they dismiss you; mark a condition (their choice), shift Danger up, Savior down."),
        MovesMasks("The Reformed","Wrong side of the tracks","When you pierce the mask of a villain, you always get to ask an additional question, even on a miss. When you pierce the mask of a hero (your call), add this question to the list:\n- what was your darkest moment?"),
        MovesMasks("The Reformed","Not so different","When you provoke someone to criminal or villainous action, you can use Danger instead of Superior."),
        MovesMasks("The Reformed","Dark past","When you confess to a serious crime you committed as a villain while in the presence of someone involved, shift Danger up and any other Label down, say what you did, and choose one:\n- No one was hurt badly by the crime\n- You aren’t in legal danger from the crime\n- You aren’t being actively pursued for extralegal retribution"),
        MovesMasks("The Reformed","Blowing off steam","When you commit a misdemeanor or small “victimless” crime, you may clear a condition of your choice."),
        MovesMasks("The Reformed","Do me a favor", "When you go to an ordinary civilian you know for a favor, roll + Mundane. On a 10+, they’ll lend you a hand. On a 7-9, they need a promise up front. On a miss, you catch them up in your superpowered nonsense, and they suffer for it."),
        MovesMasks("The Reformed","Friends in Low Places (Ask for help)", "When you come to them for help with your problems, mark obligation on them and they’ll help out within their specialty. If all their boxes are full, then they won’t help you until you help them."),
        MovesMasks("The Reformed","Friends in Low Places (Time Passes)","When time passes, roll + your highest obligation. On a 10+, they come crashing into your life with a crisis. On a 7-9, they call for a favor. On a miss, they don’t come knocking yet, but mark obligation with them—the debts are getting heavier.")
    )
    val TheNewborn = listOf(
        MovesMasks("The Newborn","Not from around here",  "When you act clueless, goofy, or confused to get out of a sticky mundane situation, roll + Freak. On a hit, you create an opportunity, a distraction, or a plausible excuse. On a 7-9, you also feel all the weight of playing the clown and of the people staring at you. The GM shifts one of your Labels up and one down. On a miss, no one is fooled, and you’ve put yourself in their crosshairs."),
        MovesMasks("The Newborn","Thermodynamic miracle","When you comfort or support someone by telling them what makes them unique, roll + Freak instead of Mundane. If they open up to you, shift Freak up and Mundane down. If they don’t, mark a condition."),
        MovesMasks("The Newborn","A mind of their own", "Your powers evolve and mutate. When you are facing an obstacle or threat that your powers would not be able to deal with, you can mark a condition to gain brand new abilities adapted to the situation. You lose these new powers once the danger is gone."),
        MovesMasks("The Newborn","Damage","You get an additional condition called Damaged. While marked, take +1 to take a powerful blow. To clear the Damaged condition, you need time, external help, or special equipment or abilities."),
        MovesMasks("The Newborn","Regeneration","When you’re taken out, you can trigger an emergency regeneration process. If you do, your body undergoes an unpredictable transformation, and in mere moments, you’re back on your feet and ready to fight. Clear three conditions and choose three from the list below:\n- Change your gender identity or presentation\n- Change your physical appearance\n- Forget all your lessons\n- Lose an important memory of a teammate; they lose Influence over you\n- Swap an ability with another one from the Newborn playbook"),
        )

    val TheInnocent = listOf(
        MovesMasks("The Innocent","Making amends",   "When you make yourself vulnerable while comforting or supporting someone you (or your future self) has fought or hurt, take +2 to the roll. If you miss or they refuse to open up, mark a condition and take a powerful blow."),
        MovesMasks("The Innocent","Growing into power","When you *unleash your powers to do something your future self can do*, mark a condition to roll + Savior instead of + Freak."),
        MovesMasks("The Innocent","See it their way","When you *reject someone’s Influence when they equate you with your future self*, roll + Savior instead of + nothing. When you accept someone’s Influence when they equate you with your future self, mark potential."),
        MovesMasks("The Innocent","What’s this thing?",  "When you ask for someone else’s guidance on the modern world, they must tell you what they think you should do or how you should act. If you act that way, clear a condition and shift Mundane up and any other Label down. If you act that way and it goes poorly, mark potential."),
        MovesMasks("The Innocent","White knight", "When you give a speech on morality and heroism, you can *provoke someone with Savior* instead of Superior."),
        MovesMasks("The Innocent","Martyr", "When you *take a powerful blow while defending someone or something*, you may shift Savior up and any other Label down.")
    )

    val TheStar = listOf(
        MovesMasks("The Star","The gossip mags","When you tap into the gossip and rumor of the celebrity industry for information on an important city figure, roll + Superior. On a hit, you can ask the GM questions. On a 10+, ask three. On a 7-9, ask one:\n- What are they up to?\n- What or who do they most care about?\n- What allies do they have? Enemies?\n- Where and when can I find them?\n- How could I make them vulnerable to me?\nOn a miss, ask one anyway, but they hear about your interest in them."),
        MovesMasks("The Star","Stage-fighting",  "When you *directly engage a threat with an audience watching*, mark a condition to roll + Superior instead of Danger."),
        MovesMasks("The Star","Time for the show",  "When you put on a flamboyant display of your powers, roll + Superior. On a 7-9, name one NPC present. On a 10+, name two NPCs present. The named NPCs must either volunteer help or information, express admiration, or ask for your help, GM’s choice. On a miss, your display catches someone watching in the wrong way."),
        MovesMasks("The Star","Take it from me",  "When you *comfort or support someone who openly admires your celebrity persona*, roll + Superior instead of Mundane."),
        MovesMasks("The Star","Cold and Cruel", "When you shut someone down, roll + Superior. On a 10+, you either inflict a condition on them, make them lose Influence over you, or take Influence over them, your choice. On a 7-9, you either each inflict a condition on the other, or both lose Influence over each other, your choice. On a miss, they gain Influence over you."),
        MovesMasks("The Star","Audience (Seek help)", "When you seek help from your audience, roll + Superior. On a hit, someone in your audience can hook you up. On a 10+, they only make a small demand. On a 7-9, their demands are a lot higher. On a miss, you’ve made a mistake, and your audience won’t help you until you’ve redeemed yourself in their eyes.")
    )
    val TheJoined = listOf(
        MovesMasks("The Joined","Other Half", "You share a deep bond with your other half. You are stronger together than you are apart, for now. If your other half is a Delinquent, Outsider, or Transformed, take two moves from their playbook: one they have and one they don’t. For all other playbooks, you share in the core extras of your other half. For instance, if your other half is an Outsider, you both hail from the same dimension/planet/etc."),
        MovesMasks("The Joined","Two of a kind (Bond)", "When time passes, you and your other half gain Influence over each other. When you or your other half pierces the other’s mask, mark a condition to take a 10+."),
        MovesMasks("The Joined","Fastball special (Bond)","When you perform a coordinated fighting maneuver with your other half, say who takes the lead and who assists. The leader rolls the adult move overwhelm a vulnerable foe. The assistant marks a condition."),
        MovesMasks("The Joined","Powers, activate! (Bond)", "When you and your other half pool your powers, say who takes the lead and who assists. The leader unleashes their powers with your combined Freak (max+4). The assistant shifts Savior down, Mundane up."),
        MovesMasks("The Joined","Four eyes are better (Bond)", "When you and your other half assess the situation from two different vantage points, one of you makes the move, and the other may either clear a condition or ask an additional question."),
        MovesMasks("The Joined","Mirror, mirror (Distinction)", "When you pierce someone’s mask, you can ask them “What are you really feeling right now?”, even on a miss. If you do, they can ask you the same question."),
        MovesMasks("The Joined","Shouldering the burden (Distinction)", "When you push yourself to do something your other half failed at or can’t do, mark a condition to use the adult move wield your powers."),
        MovesMasks("The Joined","Going solo (Distinction)",  "When you directly engage a threat entirely on your own, you can roll + Superior instead of + Danger."),
        MovesMasks("The Joined","Internal strife (Distinction)","When you snipe about your other half behind their back, remove one Team from the pool and clear a condition.")
    )
    val ColectionComplete = listOf (
        TheBeacon,
        TheBull,
        TheDelinquent,
        TheDoomed,
        TheJanus,
        TheLegacy,
        TheNova,
        TheOutsider,
        TheProtege,
        TheTransformed,
        TheReformed,
        TheNewborn,
        TheInnocent,
        TheStar,
        TheJoined,
        TheBrain,
        TheSoldier,
        TheHarbinger,
        TheNomad,
        TheScion,
    )
}
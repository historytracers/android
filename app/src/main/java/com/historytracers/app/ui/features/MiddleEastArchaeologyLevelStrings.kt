// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

// Questions, answers and explanations, written for children from 7 to 12 years old. The title and the
// clues of each level come from the smartphone JSON.

val EnMiddleEastArchaeologyLevels = listOf(
    // Kings Before the Flood
    SourceLevel(
        contentId = "ff1f200a-03ee-4fdb-a586-df3a1697af38",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Was Alulim a real person?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "We cannot accept it. Only one text talks about him, and nobody can live for 28,800 years.",
                        why = "Correct! He is a king from an old story, and we call this kind of person mythological.",
                    ),
                    SourceOption(
                        text = "Yes. The list is very old, so everything on it is true.",
                        why = "Old texts can mix real things and stories.",
                    ),
                    SourceOption(
                        text = "Yes, because the list gives the exact number of years.",
                        why = "An exact number can also be impossible.",
                    ),
                ),
            ),
            SourceStep(
                question = "So, what does this list show us?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "What the people who wrote it believed.",
                        why = "Exactly! It is a good clue about their beliefs, not about the lives of these kings.",
                    ),
                    SourceOption(
                        text = "That a flood covered the whole world.",
                        why = "There was no flood that covered the whole world. The authors wrote about the world they knew.",
                    ),
                ),
            ),
        ),
    ),
    // Two Numbers for the Same King
    SourceLevel(
        contentId = "8c4bb513-f85c-411d-b7f6-b7301870a9e6",
        kind = "primary",
        steps = listOf(
            SourceStep(
                question = "The copies give different numbers. What can we say?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "The list includes this king, but we do not know which number was the first one.",
                        why = "Correct! We say what the copies have in common, and leave the rest open.",
                    ),
                    SourceOption(
                        text = "He ruled for 960 years, because it is the bigger number.",
                        why = "A bigger number is not a better clue.",
                    ),
                    SourceOption(
                        text = "He ruled for 930 years, the number in the middle.",
                        why = "No copy says 930. We would be inventing a number.",
                    ),
                ),
            ),
            SourceStep(
                question = "Do these numbers prove that he existed?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. Nobody can rule for 900 years, and there are no other clues about him.",
                        why = "Exactly! Two impossible numbers do not make one good clue.",
                    ),
                    SourceOption(
                        text = "Yes. 900 years is easier to believe than 960.",
                        why = "It is a little smaller, but it is still impossible.",
                    ),
                ),
            ),
        ),
    ),
    // Enmebaragesi: The Vase and the List
    SourceLevel(
        contentId = "9bef2a31-e1bf-4303-9f30-671811f3d9e3",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "What does the vase tell us?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "That this king existed and ruled Kish.",
                        why = "Correct! The vase has his name and says that he was a king.",
                    ),
                    SourceOption(
                        text = "That he ruled for 900 years.",
                        why = "The vase does not say how long he ruled.",
                    ),
                    SourceOption(
                        text = "That everything on the list is true.",
                        why = "The vase talks about one king only, not about all the others.",
                    ),
                ),
            ),
            SourceStep(
                question = "He existed. So did he rule for 900 years?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. The person can be real, and the number can be wrong.",
                        why = "Exactly! We accept the king, but not the impossible number.",
                    ),
                    SourceOption(
                        text = "Yes, because the list was right about his name.",
                        why = "A text can be right about one thing and wrong about another.",
                    ),
                ),
            ),
        ),
    ),
    // Aga, Son of Enmebaragesi
    SourceLevel(
        contentId = "06e0985b-c959-49da-b64d-6bbfb219ec0a",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Are we sure that Aga existed, like his father?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. We only have a list and a poem, and both were written later.",
                        why = "Correct! We need a clue from his own time to be sure.",
                    ),
                    SourceOption(
                        text = "Yes. If the father was real, the son was real too.",
                        why = "It is the same list that says he was the son. We need another clue.",
                    ),
                    SourceOption(
                        text = "Yes, because two texts talk about him.",
                        why = "Two later texts are not the same as one clue from his time.",
                    ),
                ),
            ),
            SourceStep(
                question = "What do we write in the family tree?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "That the list says he was the son, and that we are not sure about him.",
                        why = "Exactly! We show the clue and also our doubt.",
                    ),
                    SourceOption(
                        text = "Nothing. We take him out of the tree.",
                        why = "We can keep him there if we explain our doubts.",
                    ),
                ),
            ),
        ),
    ),
    // Enmerkar: Son or Grandson?
    SourceLevel(
        contentId = "49c753bc-9341-4da6-8dc3-53b7336d7735",
        kind = "primary",
        steps = listOf(
            SourceStep(
                question = "The texts do not agree. What can we say?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "The old stories link him to Utu, but we do not know exactly how.",
                        why = "Correct! All the texts agree on the link. They only disagree on whether he was a son or a grandson.",
                    ),
                    SourceOption(
                        text = "The poems are right, because they are longer.",
                        why = "A longer story is not always a better clue.",
                    ),
                    SourceOption(
                        text = "Enmerkar never existed, because the texts do not agree.",
                        why = "When texts disagree on one thing, it does not mean that everything is false.",
                    ),
                ),
            ),
            SourceStep(
                question = "How do we show this in the family tree?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "We choose one version, write \"maybe\", and also tell the other version.",
                        why = "Exactly! This way, everyone can see both versions.",
                    ),
                    SourceOption(
                        text = "We show only one version and hide the other.",
                        why = "Hiding a clue is not fair to the people who read the tree.",
                    ),
                ),
            ),
        ),
    ),
    // Gilgamesh: The King and the Story
    SourceLevel(
        contentId = "885bced0-aae9-43ad-af36-073d73c3ede8",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Does the story prove his adventures?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. It is a story. The writing on the walls is a better clue about the king.",
                        why = "Correct! The hero of the story and the real king are not the same thing.",
                    ),
                    SourceOption(
                        text = "Yes. It is a very famous story.",
                        why = "Famous stories can be invented too.",
                    ),
                    SourceOption(
                        text = "Yes, because Gilgamesh wrote it.",
                        why = "He did not write it. Other people joined older texts to make it.",
                    ),
                ),
            ),
            SourceStep(
                question = "In the story, Lugalbanda seems to be his father. Can we be sure?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. The King List says something different about his father, so we write \"maybe\".",
                        why = "Exactly! When the clues do not agree, we show our doubt.",
                    ),
                    SourceOption(
                        text = "Yes. The story says it very clearly.",
                        why = "The story does not say it clearly, and the list tells another version.",
                    ),
                ),
            ),
        ),
    ),
    // Meskalamdug: A King Missing from the List
    SourceLevel(
        contentId = "c64817c5-adfb-48e3-95c2-b0b0e0073047",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "He is not on the list. Do we forget him?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. The objects from his time show that he was a king.",
                        why = "Correct! Objects from his own time are better clues than a list made later.",
                    ),
                    SourceOption(
                        text = "Yes. If he was important, he would be on the list.",
                        why = "Lists can forget people, even important ones.",
                    ),
                ),
            ),
            SourceStep(
                question = "How do we link him to Mesannepada in the family tree?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "With a \"maybe\": he may be the grandfather.",
                        why = "Exactly! Both were real, but we are not sure how they were related.",
                    ),
                    SourceOption(
                        text = "As father and son, because both ruled the same city.",
                        why = "Two kings of the same city may not be from the same family.",
                    ),
                    SourceOption(
                        text = "We cannot link them at all.",
                        why = "We can, if we explain that it is only an idea.",
                    ),
                ),
            ),
        ),
    ),
    // Two Brothers: Aannepada and Meskiagunna
    SourceLevel(
        contentId = "55b69c5f-6bfe-48be-ba48-b05c3398fb36",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Which son do we know from a clue of his own time?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Aannepada, who is on the tablet.",
                        why = "Correct! The tablet has his name and the name of his father.",
                    ),
                    SourceOption(
                        text = "Meskiagunna, who is on the list.",
                        why = "The list was written much later.",
                    ),
                    SourceOption(
                        text = "Neither of them.",
                        why = "Look again: the tablet talks about one of them.",
                    ),
                ),
            ),
            SourceStep(
                question = "And what do we say about Meskiagunna?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Maybe he existed, or maybe the list mixed up the two names.",
                        why = "Exactly! Without more clues, we leave the question open.",
                    ),
                    SourceOption(
                        text = "He was real, because his brother was real.",
                        why = "Each person needs a clue of their own.",
                    ),
                ),
            ),
        ),
    ),
    // Mesannepada, “King of Kish”
    SourceLevel(
        contentId = "7bc45bd9-dfc8-42a3-bd60-2cd1e3751358",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Did his family come from Kish?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "We have no clue about this. Maybe he used the title to look more important.",
                        why = "Correct! A title can show what a king wanted people to think.",
                    ),
                    SourceOption(
                        text = "Yes. A king always uses the name of the city of his family.",
                        why = "No clue links his family to Kish.",
                    ),
                ),
            ),
            SourceStep(
                question = "Was Ninbanda the name of his wife?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Maybe. It can be her name, or a title like \"queen\".",
                        why = "Exactly! We write the word and explain the doubt.",
                    ),
                    SourceOption(
                        text = "Yes. Every word written on an object is a name.",
                        why = "Objects can also have titles, like \"king\" and \"queen\".",
                    ),
                    SourceOption(
                        text = "No, so we take her out of the family tree.",
                        why = "She existed. We are only not sure about her name.",
                    ),
                ),
            ),
        ),
    ),
    // Three Kings without Names
    SourceLevel(
        contentId = "5039bc17-662f-4c09-9ceb-07e357655b6e",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "What do we write for the first two kings?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "\"Unknown\", and that they were the first and the second.",
                        why = "Correct! We write only what the clue tells us.",
                    ),
                    SourceOption(
                        text = "The names of the first kings of the other list.",
                        why = "Nobody knows if they are the same people. We would be guessing.",
                    ),
                    SourceOption(
                        text = "Nothing. We forget them.",
                        why = "The list says that they existed. We can write that we do not know their names.",
                    ),
                ),
            ),
            SourceStep(
                question = "Were these three kings from the same family?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "We do not know. The list does not say it.",
                        why = "Exactly! \"I do not know\" can be the best answer.",
                    ),
                    SourceOption(
                        text = "Yes. Kings of the same place are always one family.",
                        why = "A new king can come from another family.",
                    ),
                ),
            ),
        ),
    ),
    // The Twelve Kings of Awan
    SourceLevel(
        contentId = "652bb03e-b127-4478-904c-e45a2ff18a7f",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Was Luhishshan a real person?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Yes. A text from his own time talks about him.",
                        why = "Correct! Now we have two clues, and one of them is from his time.",
                    ),
                    SourceOption(
                        text = "No. The list was written too late.",
                        why = "A late list can have real people. We look for other clues.",
                    ),
                ),
            ),
            SourceStep(
                question = "And the first seven kings?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "We cannot be sure, because they are only on this list.",
                        why = "Exactly! A clue about one king does not prove the others.",
                    ),
                    SourceOption(
                        text = "They were real, because the eighth king was real.",
                        why = "Each person needs a clue of their own.",
                    ),
                    SourceOption(
                        text = "They were the father and the grandfathers of Luhishshan.",
                        why = "The list does not say that they were his family.",
                    ),
                ),
            ),
        ),
    ),
    // A King Who Wrote About Himself
    SourceLevel(
        contentId = "bb977734-e263-42d9-9358-7d433ab55793",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Which clue tells us more about Puzur-Inshushinak?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "The texts from his own time.",
                        why = "Correct! They were made when he was alive.",
                    ),
                    SourceOption(
                        text = "The list of the twelve kings.",
                        why = "The list was written much later.",
                    ),
                ),
            ),
            SourceStep(
                question = "Was he the son of Hita?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "We cannot say that. There may be 180 years between them.",
                        why = "Exactly! Coming next on a list does not make someone a son.",
                    ),
                    SourceOption(
                        text = "Yes, because he comes right after Hita on the list.",
                        why = "A list shows an order. It does not show who was the father.",
                    ),
                    SourceOption(
                        text = "Yes, because their names look alike.",
                        why = "Look again: Hita and Puzur-Inshushinak are very different names.",
                    ),
                ),
            ),
        ),
    ),
    // A Name That Nobody Can Read
    SourceLevel(
        contentId = "34db93b1-a3f1-4089-a324-16df199ac5c6",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Which name do we write?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "\"Unknown\", and we explain the two ideas.",
                        why = "Correct! We do not choose a name without a good clue.",
                    ),
                    SourceOption(
                        text = "The newest idea.",
                        why = "New ideas also need good clues.",
                    ),
                ),
            ),
            SourceStep(
                question = "290 years is less than 900. So was he a real king?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "We cannot say that. 290 years is still impossible.",
                        why = "Exactly! A smaller impossible number is still impossible.",
                    ),
                    SourceOption(
                        text = "Yes. The number is smaller, so it is true.",
                        why = "Nobody can live for 290 years.",
                    ),
                    SourceOption(
                        text = "Yes, but only the kings with the smallest numbers were real.",
                        why = "A small number is not a clue. We need objects or texts from their time.",
                    ),
                ),
            ),
        ),
    ),
)

val PtMiddleEastArchaeologyLevels = listOf(
    // Reis antes do dilúvio
    SourceLevel(
        contentId = "ff1f200a-03ee-4fdb-a586-df3a1697af38",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Alulim foi uma pessoa real?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não podemos aceitar isso. Só um texto fala dele, e ninguém vive 28.800 anos.",
                        why = "Correto! Ele é um rei de uma história antiga, e chamamos esse tipo de pessoa de mitológica.",
                    ),
                    SourceOption(
                        text = "Sim. A lista é muito antiga, então tudo nela é verdade.",
                        why = "Textos antigos podem misturar coisas reais e histórias.",
                    ),
                    SourceOption(
                        text = "Sim, porque a lista dá o número exato de anos.",
                        why = "Um número exato também pode ser impossível.",
                    ),
                ),
            ),
            SourceStep(
                question = "Então, o que esta lista nos mostra?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Aquilo em que as pessoas que a escreveram acreditavam.",
                        why = "Exatamente! Ela é uma boa pista sobre as crenças delas, e não sobre a vida destes reis.",
                    ),
                    SourceOption(
                        text = "Que um dilúvio cobriu o mundo inteiro.",
                        why = "Nenhum dilúvio cobriu o mundo inteiro. Os autores escreveram sobre o mundo que conheciam.",
                    ),
                ),
            ),
        ),
    ),
    // Dois números para o mesmo rei
    SourceLevel(
        contentId = "8c4bb513-f85c-411d-b7f6-b7301870a9e6",
        kind = "primary",
        steps = listOf(
            SourceStep(
                question = "As cópias dão números diferentes. O que podemos dizer?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "A lista inclui este rei, mas não sabemos qual número foi o primeiro.",
                        why = "Correto! Dizemos o que as cópias têm em comum e deixamos o resto em aberto.",
                    ),
                    SourceOption(
                        text = "Ele governou por 960 anos, porque é o número maior.",
                        why = "Um número maior não é uma pista melhor.",
                    ),
                    SourceOption(
                        text = "Ele governou por 930 anos, o número do meio.",
                        why = "Nenhuma cópia diz 930. Estaríamos inventando um número.",
                    ),
                ),
            ),
            SourceStep(
                question = "Estes números provam que ele existiu?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. Ninguém governa por 900 anos, e não há outras pistas sobre ele.",
                        why = "Exatamente! Dois números impossíveis não formam uma boa pista.",
                    ),
                    SourceOption(
                        text = "Sim. É mais fácil acreditar em 900 anos do que em 960.",
                        why = "É um pouco menos, mas continua impossível.",
                    ),
                ),
            ),
        ),
    ),
    // Enmebaragesi: o vaso e a lista
    SourceLevel(
        contentId = "9bef2a31-e1bf-4303-9f30-671811f3d9e3",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "O que o vaso nos conta?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Que este rei existiu e governou Kish.",
                        why = "Correto! O vaso tem o nome dele e diz que ele era rei.",
                    ),
                    SourceOption(
                        text = "Que ele governou por 900 anos.",
                        why = "O vaso não diz quanto tempo ele governou.",
                    ),
                    SourceOption(
                        text = "Que tudo na lista é verdade.",
                        why = "O vaso fala de um só rei, e não de todos os outros.",
                    ),
                ),
            ),
            SourceStep(
                question = "Ele existiu. Então governou por 900 anos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. A pessoa pode ser real, e o número pode estar errado.",
                        why = "Exatamente! Aceitamos o rei, mas não o número impossível.",
                    ),
                    SourceOption(
                        text = "Sim, porque a lista acertou o nome dele.",
                        why = "Um texto pode acertar uma coisa e errar outra.",
                    ),
                ),
            ),
        ),
    ),
    // Aga, filho de Enmebaragesi
    SourceLevel(
        contentId = "06e0985b-c959-49da-b64d-6bbfb219ec0a",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Temos certeza de que Aga existiu, como o pai dele?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. Temos somente uma lista e um poema, escritos mais tarde.",
                        why = "Correto! Precisamos de uma pista da época dele para ter certeza.",
                    ),
                    SourceOption(
                        text = "Sim. Se o pai era real, o filho também era.",
                        why = "É a mesma lista que diz que ele era o filho. Precisamos de outra pista.",
                    ),
                    SourceOption(
                        text = "Sim, porque dois textos falam dele.",
                        why = "Dois textos escritos mais tarde não valem o mesmo que uma pista da época dele.",
                    ),
                ),
            ),
            SourceStep(
                question = "O que escrevemos na árvore genealógica?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Que a lista diz que ele era o filho, e que não temos certeza sobre ele.",
                        why = "Exatamente! Mostramos a pista e também a nossa dúvida.",
                    ),
                    SourceOption(
                        text = "Nada. Nós o tiramos da árvore.",
                        why = "Podemos deixá-lo ali se explicarmos as nossas dúvidas.",
                    ),
                ),
            ),
        ),
    ),
    // Enmerkar: filho ou neto?
    SourceLevel(
        contentId = "49c753bc-9341-4da6-8dc3-53b7336d7735",
        kind = "primary",
        steps = listOf(
            SourceStep(
                question = "Os textos não concordam. O que podemos dizer?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "As histórias antigas o ligam a Utu, mas não sabemos exatamente como.",
                        why = "Correto! Todos os textos concordam com a ligação. Eles só discordam se ele era filho ou neto.",
                    ),
                    SourceOption(
                        text = "Os poemas estão certos, porque são mais longos.",
                        why = "Uma história mais longa nem sempre é uma pista melhor.",
                    ),
                    SourceOption(
                        text = "Enmerkar nunca existiu, porque os textos não concordam.",
                        why = "Quando os textos discordam em uma coisa, isso não quer dizer que tudo é falso.",
                    ),
                ),
            ),
            SourceStep(
                question = "Como mostramos isso na árvore genealógica?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Escolhemos uma versão, escrevemos \"talvez\" e contamos também a outra.",
                        why = "Exatamente! Assim, todos podem ver as duas versões.",
                    ),
                    SourceOption(
                        text = "Mostramos só uma versão e escondemos a outra.",
                        why = "Esconder uma pista não é justo com quem lê a árvore.",
                    ),
                ),
            ),
        ),
    ),
    // Gilgamesh: o rei e a história
    SourceLevel(
        contentId = "885bced0-aae9-43ad-af36-073d73c3ede8",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "A história prova as aventuras dele?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. É uma história. A escrita nas muralhas é uma pista melhor sobre o rei.",
                        why = "Correto! O herói da história e o rei de verdade não são a mesma coisa.",
                    ),
                    SourceOption(
                        text = "Sim. É uma história muito famosa.",
                        why = "Histórias famosas também podem ser inventadas.",
                    ),
                    SourceOption(
                        text = "Sim, porque Gilgamesh a escreveu.",
                        why = "Ele não a escreveu. Outras pessoas juntaram textos mais antigos para fazê-la.",
                    ),
                ),
            ),
            SourceStep(
                question = "Na história, Lugalbanda parece ser o pai dele. Podemos ter certeza?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. A Lista dos Reis diz algo diferente sobre o pai dele, então escrevemos \"talvez\".",
                        why = "Exatamente! Quando as pistas não concordam, mostramos a nossa dúvida.",
                    ),
                    SourceOption(
                        text = "Sim. A história diz isso muito claramente.",
                        why = "A história não diz isso claramente, e a lista conta outra versão.",
                    ),
                ),
            ),
        ),
    ),
    // Meskalamdug: um rei que falta na lista
    SourceLevel(
        contentId = "c64817c5-adfb-48e3-95c2-b0b0e0073047",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Ele não está na lista. Nós o esquecemos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. Os objetos da época dele mostram que ele era rei.",
                        why = "Correto! Objetos da época dele são pistas melhores do que uma lista feita mais tarde.",
                    ),
                    SourceOption(
                        text = "Sim. Se fosse importante, estaria na lista.",
                        why = "As listas podem esquecer pessoas, até as importantes.",
                    ),
                ),
            ),
            SourceStep(
                question = "Como o ligamos a Mesannepada na árvore genealógica?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Com um \"talvez\": ele pode ser o avô.",
                        why = "Exatamente! Os dois foram reais, mas não temos certeza do parentesco.",
                    ),
                    SourceOption(
                        text = "Como pai e filho, porque os dois governaram a mesma cidade.",
                        why = "Dois reis da mesma cidade podem não ser da mesma família.",
                    ),
                    SourceOption(
                        text = "Não podemos ligá-los de jeito nenhum.",
                        why = "Podemos, se explicarmos que é somente uma ideia.",
                    ),
                ),
            ),
        ),
    ),
    // Dois irmãos: Aannepada e Meskiagunna
    SourceLevel(
        contentId = "55b69c5f-6bfe-48be-ba48-b05c3398fb36",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Qual filho conhecemos por uma pista da época dele?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Aannepada, que está na tábua.",
                        why = "Correto! A tábua tem o nome dele e o nome do pai.",
                    ),
                    SourceOption(
                        text = "Meskiagunna, que está na lista.",
                        why = "A lista foi escrita muito depois.",
                    ),
                    SourceOption(
                        text = "Nenhum dos dois.",
                        why = "Olhe de novo: a tábua fala de um deles.",
                    ),
                ),
            ),
            SourceStep(
                question = "E o que dizemos sobre Meskiagunna?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Talvez ele tenha existido, ou talvez a lista tenha confundido os dois nomes.",
                        why = "Exatamente! Sem mais pistas, deixamos a pergunta em aberto.",
                    ),
                    SourceOption(
                        text = "Ele era real, porque o irmão dele era real.",
                        why = "Cada pessoa precisa da sua própria pista.",
                    ),
                ),
            ),
        ),
    ),
    // Mesannepada, “rei de Kish”
    SourceLevel(
        contentId = "7bc45bd9-dfc8-42a3-bd60-2cd1e3751358",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "A família dele veio de Kish?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não temos pistas sobre isso. Talvez ele usasse o título para parecer mais importante.",
                        why = "Correto! Um título pode mostrar o que um rei queria que as pessoas pensassem.",
                    ),
                    SourceOption(
                        text = "Sim. Um rei sempre usa o nome da cidade da sua família.",
                        why = "Nenhuma pista liga a família dele a Kish.",
                    ),
                ),
            ),
            SourceStep(
                question = "Ninbanda era o nome da esposa dele?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Talvez. Pode ser o nome dela, ou um título como \"rainha\".",
                        why = "Exatamente! Escrevemos a palavra e explicamos a dúvida.",
                    ),
                    SourceOption(
                        text = "Sim. Toda palavra escrita em um objeto é um nome.",
                        why = "Os objetos também podem ter títulos, como \"rei\" e \"rainha\".",
                    ),
                    SourceOption(
                        text = "Não, então a tiramos da árvore genealógica.",
                        why = "Ela existiu. Só não temos certeza do nome dela.",
                    ),
                ),
            ),
        ),
    ),
    // Três reis sem nome
    SourceLevel(
        contentId = "5039bc17-662f-4c09-9ceb-07e357655b6e",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "O que escrevemos para os dois primeiros reis?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "\"Desconhecido\", e que eles foram o primeiro e o segundo.",
                        why = "Correto! Escrevemos somente o que a pista nos conta.",
                    ),
                    SourceOption(
                        text = "Os nomes dos primeiros reis da outra lista.",
                        why = "Ninguém sabe se são as mesmas pessoas. Seria um palpite.",
                    ),
                    SourceOption(
                        text = "Nada. Nós os esquecemos.",
                        why = "A lista diz que eles existiram. Podemos escrever que não sabemos os nomes deles.",
                    ),
                ),
            ),
            SourceStep(
                question = "Estes três reis eram da mesma família?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não sabemos. A lista não diz.",
                        why = "Exatamente! \"Não sei\" pode ser a melhor resposta.",
                    ),
                    SourceOption(
                        text = "Sim. Reis do mesmo lugar são sempre uma família.",
                        why = "Um novo rei pode vir de outra família.",
                    ),
                ),
            ),
        ),
    ),
    // Os doze reis de Awan
    SourceLevel(
        contentId = "652bb03e-b127-4478-904c-e45a2ff18a7f",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Luhishshan foi uma pessoa real?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sim. Um texto da época dele fala sobre ele.",
                        why = "Correto! Agora temos duas pistas, e uma delas é da época dele.",
                    ),
                    SourceOption(
                        text = "Não. A lista foi escrita tarde demais.",
                        why = "Uma lista feita mais tarde pode ter pessoas reais. Procuramos outras pistas.",
                    ),
                ),
            ),
            SourceStep(
                question = "E os sete primeiros reis?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não podemos ter certeza, porque eles estão somente nesta lista.",
                        why = "Exatamente! Uma pista sobre um rei não prova os outros.",
                    ),
                    SourceOption(
                        text = "Eles eram reais, porque o oitavo rei era real.",
                        why = "Cada pessoa precisa da sua própria pista.",
                    ),
                    SourceOption(
                        text = "Eles eram o pai e os avós de Luhishshan.",
                        why = "A lista não diz que eles eram da família dele.",
                    ),
                ),
            ),
        ),
    ),
    // Um rei que escreveu sobre si mesmo
    SourceLevel(
        contentId = "bb977734-e263-42d9-9358-7d433ab55793",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Qual pista nos conta mais sobre Puzur-Inshushinak?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Os textos da época dele.",
                        why = "Correto! Eles foram feitos quando ele estava vivo.",
                    ),
                    SourceOption(
                        text = "A lista dos doze reis.",
                        why = "A lista foi escrita muito depois.",
                    ),
                ),
            ),
            SourceStep(
                question = "Ele era filho de Hita?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não podemos dizer isso. Pode haver 180 anos entre os dois.",
                        why = "Exatamente! Vir em seguida em uma lista não faz de alguém um filho.",
                    ),
                    SourceOption(
                        text = "Sim, porque ele vem logo depois de Hita na lista.",
                        why = "Uma lista mostra uma ordem. Ela não mostra quem era o pai.",
                    ),
                    SourceOption(
                        text = "Sim, porque os nomes deles são parecidos.",
                        why = "Olhe de novo: Hita e Puzur-Inshushinak são nomes muito diferentes.",
                    ),
                ),
            ),
        ),
    ),
    // Um nome que ninguém consegue ler
    SourceLevel(
        contentId = "34db93b1-a3f1-4089-a324-16df199ac5c6",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Qual nome escrevemos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "\"Desconhecido\", e explicamos as duas ideias.",
                        why = "Correto! Não escolhemos um nome sem uma boa pista.",
                    ),
                    SourceOption(
                        text = "A ideia mais nova.",
                        why = "Ideias novas também precisam de boas pistas.",
                    ),
                ),
            ),
            SourceStep(
                question = "290 anos é menos que 900. Então ele foi um rei de verdade?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não podemos dizer isso. 290 anos ainda é impossível.",
                        why = "Exatamente! Um número impossível menor continua impossível.",
                    ),
                    SourceOption(
                        text = "Sim. O número é menor, então é verdade.",
                        why = "Ninguém vive 290 anos.",
                    ),
                    SourceOption(
                        text = "Sim, mas só os reis com os menores números eram reais.",
                        why = "Um número pequeno não é uma pista. Precisamos de objetos ou textos da época deles.",
                    ),
                ),
            ),
        ),
    ),
)

val EsMiddleEastArchaeologyLevels = listOf(
    // Reyes antes del diluvio
    SourceLevel(
        contentId = "ff1f200a-03ee-4fdb-a586-df3a1697af38",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "¿Alulim fue una persona real?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No podemos aceptarlo. Solo un texto habla de él, y nadie vive 28.800 años.",
                        why = "¡Correcto! Es un rey de una historia antigua, y a este tipo de persona la llamamos mitológica.",
                    ),
                    SourceOption(
                        text = "Sí. La lista es muy antigua, así que todo en ella es verdad.",
                        why = "Los textos antiguos pueden mezclar cosas reales e historias.",
                    ),
                    SourceOption(
                        text = "Sí, porque la lista da el número exacto de años.",
                        why = "Un número exacto también puede ser imposible.",
                    ),
                ),
            ),
            SourceStep(
                question = "Entonces, ¿qué nos muestra esta lista?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Lo que creían las personas que la escribieron.",
                        why = "¡Exactamente! Es una buena pista sobre sus creencias, no sobre la vida de estos reyes.",
                    ),
                    SourceOption(
                        text = "Que un diluvio cubrió el mundo entero.",
                        why = "Ningún diluvio cubrió el mundo entero. Los autores escribieron sobre el mundo que conocían.",
                    ),
                ),
            ),
        ),
    ),
    // Dos números para el mismo rey
    SourceLevel(
        contentId = "8c4bb513-f85c-411d-b7f6-b7301870a9e6",
        kind = "primary",
        steps = listOf(
            SourceStep(
                question = "Las copias dan números diferentes. ¿Qué podemos decir?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "La lista incluye a este rey, pero no sabemos cuál número fue el primero.",
                        why = "¡Correcto! Decimos lo que las copias tienen en común y dejamos el resto abierto.",
                    ),
                    SourceOption(
                        text = "Gobernó 960 años, porque es el número mayor.",
                        why = "Un número mayor no es una pista mejor.",
                    ),
                    SourceOption(
                        text = "Gobernó 930 años, el número del medio.",
                        why = "Ninguna copia dice 930. Estaríamos inventando un número.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Estos números prueban que existió?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. Nadie gobierna 900 años, y no hay otras pistas sobre él.",
                        why = "¡Exactamente! Dos números imposibles no forman una buena pista.",
                    ),
                    SourceOption(
                        text = "Sí. Es más fácil creer en 900 años que en 960.",
                        why = "Es un poco menos, pero sigue siendo imposible.",
                    ),
                ),
            ),
        ),
    ),
    // Enmebaragesi: el vaso y la lista
    SourceLevel(
        contentId = "9bef2a31-e1bf-4303-9f30-671811f3d9e3",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "¿Qué nos cuenta el vaso?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Que este rey existió y gobernó Kish.",
                        why = "¡Correcto! El vaso tiene su nombre y dice que era rey.",
                    ),
                    SourceOption(
                        text = "Que gobernó 900 años.",
                        why = "El vaso no dice cuánto tiempo gobernó.",
                    ),
                    SourceOption(
                        text = "Que todo en la lista es verdad.",
                        why = "El vaso habla de un solo rey, no de todos los demás.",
                    ),
                ),
            ),
            SourceStep(
                question = "Él existió. Entonces, ¿gobernó 900 años?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. La persona puede ser real, y el número puede estar mal.",
                        why = "¡Exactamente! Aceptamos al rey, pero no el número imposible.",
                    ),
                    SourceOption(
                        text = "Sí, porque la lista acertó su nombre.",
                        why = "Un texto puede acertar en una cosa y equivocarse en otra.",
                    ),
                ),
            ),
        ),
    ),
    // Aga, hijo de Enmebaragesi
    SourceLevel(
        contentId = "06e0985b-c959-49da-b64d-6bbfb219ec0a",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "¿Estamos seguros de que Aga existió, como su padre?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. Solo tenemos una lista y un poema, escritos más tarde.",
                        why = "¡Correcto! Necesitamos una pista de su época para estar seguros.",
                    ),
                    SourceOption(
                        text = "Sí. Si el padre era real, el hijo también.",
                        why = "Es la misma lista la que dice que era el hijo. Necesitamos otra pista.",
                    ),
                    SourceOption(
                        text = "Sí, porque dos textos hablan de él.",
                        why = "Dos textos escritos más tarde no valen lo mismo que una pista de su época.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Qué escribimos en el árbol genealógico?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Que la lista dice que era el hijo, y que no estamos seguros sobre él.",
                        why = "¡Exactamente! Mostramos la pista y también nuestra duda.",
                    ),
                    SourceOption(
                        text = "Nada. Lo quitamos del árbol.",
                        why = "Podemos dejarlo ahí si explicamos nuestras dudas.",
                    ),
                ),
            ),
        ),
    ),
    // Enmerkar: ¿hijo o nieto?
    SourceLevel(
        contentId = "49c753bc-9341-4da6-8dc3-53b7336d7735",
        kind = "primary",
        steps = listOf(
            SourceStep(
                question = "Los textos no concuerdan. ¿Qué podemos decir?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Las historias antiguas lo unen a Utu, pero no sabemos exactamente cómo.",
                        why = "¡Correcto! Todos los textos concuerdan en la unión. Solo discrepan en si era hijo o nieto.",
                    ),
                    SourceOption(
                        text = "Los poemas tienen razón, porque son más largos.",
                        why = "Una historia más larga no siempre es una pista mejor.",
                    ),
                    SourceOption(
                        text = "Enmerkar nunca existió, porque los textos no concuerdan.",
                        why = "Cuando los textos discrepan en una cosa, no quiere decir que todo sea falso.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Cómo lo mostramos en el árbol genealógico?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Elegimos una versión, escribimos \"quizás\" y contamos también la otra.",
                        why = "¡Exactamente! Así todos pueden ver las dos versiones.",
                    ),
                    SourceOption(
                        text = "Mostramos solo una versión y escondemos la otra.",
                        why = "Esconder una pista no es justo para quien lee el árbol.",
                    ),
                ),
            ),
        ),
    ),
    // Gilgamesh: el rey y la historia
    SourceLevel(
        contentId = "885bced0-aae9-43ad-af36-073d73c3ede8",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "¿La historia prueba sus aventuras?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. Es una historia. La escritura de las murallas es una pista mejor sobre el rey.",
                        why = "¡Correcto! El héroe de la historia y el rey de verdad no son lo mismo.",
                    ),
                    SourceOption(
                        text = "Sí. Es una historia muy famosa.",
                        why = "Las historias famosas también pueden ser inventadas.",
                    ),
                    SourceOption(
                        text = "Sí, porque Gilgamesh la escribió.",
                        why = "Él no la escribió. Otras personas juntaron textos más antiguos para hacerla.",
                    ),
                ),
            ),
            SourceStep(
                question = "En la historia, Lugalbanda parece ser su padre. ¿Podemos estar seguros?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. La Lista de los Reyes dice algo diferente sobre su padre, así que escribimos \"quizás\".",
                        why = "¡Exactamente! Cuando las pistas no concuerdan, mostramos nuestra duda.",
                    ),
                    SourceOption(
                        text = "Sí. La historia lo dice muy claramente.",
                        why = "La historia no lo dice claramente, y la lista cuenta otra versión.",
                    ),
                ),
            ),
        ),
    ),
    // Meskalamdug: un rey que falta en la lista
    SourceLevel(
        contentId = "c64817c5-adfb-48e3-95c2-b0b0e0073047",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "No está en la lista. ¿Lo olvidamos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. Los objetos de su época muestran que era rey.",
                        why = "¡Correcto! Los objetos de su época son mejores pistas que una lista hecha más tarde.",
                    ),
                    SourceOption(
                        text = "Sí. Si fuera importante, estaría en la lista.",
                        why = "Las listas pueden olvidar a personas, incluso a las importantes.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Cómo lo unimos a Mesannepada en el árbol genealógico?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Con un \"quizás\": puede ser el abuelo.",
                        why = "¡Exactamente! Los dos fueron reales, pero no estamos seguros de su parentesco.",
                    ),
                    SourceOption(
                        text = "Como padre e hijo, porque los dos gobernaron la misma ciudad.",
                        why = "Dos reyes de la misma ciudad pueden no ser de la misma familia.",
                    ),
                    SourceOption(
                        text = "No podemos unirlos de ninguna manera.",
                        why = "Sí podemos, si explicamos que es solo una idea.",
                    ),
                ),
            ),
        ),
    ),
    // Dos hermanos: Aannepada y Meskiagunna
    SourceLevel(
        contentId = "55b69c5f-6bfe-48be-ba48-b05c3398fb36",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "¿A qué hijo conocemos por una pista de su época?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "A Aannepada, que está en la tablilla.",
                        why = "¡Correcto! La tablilla tiene su nombre y el nombre de su padre.",
                    ),
                    SourceOption(
                        text = "A Meskiagunna, que está en la lista.",
                        why = "La lista se escribió mucho después.",
                    ),
                    SourceOption(
                        text = "A ninguno de los dos.",
                        why = "Mira otra vez: la tablilla habla de uno de ellos.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Y qué decimos sobre Meskiagunna?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Quizás existió, o quizás la lista confundió los dos nombres.",
                        why = "¡Exactamente! Sin más pistas, dejamos la pregunta abierta.",
                    ),
                    SourceOption(
                        text = "Era real, porque su hermano era real.",
                        why = "Cada persona necesita su propia pista.",
                    ),
                ),
            ),
        ),
    ),
    // Mesannepada, “rey de Kish”
    SourceLevel(
        contentId = "7bc45bd9-dfc8-42a3-bd60-2cd1e3751358",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "¿Su familia venía de Kish?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No tenemos pistas sobre eso. Quizás usaba el título para parecer más importante.",
                        why = "¡Correcto! Un título puede mostrar lo que un rey quería que la gente pensara.",
                    ),
                    SourceOption(
                        text = "Sí. Un rey siempre usa el nombre de la ciudad de su familia.",
                        why = "Ninguna pista une a su familia con Kish.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Ninbanda era el nombre de su esposa?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Quizás. Puede ser su nombre, o un título como \"reina\".",
                        why = "¡Exactamente! Escribimos la palabra y explicamos la duda.",
                    ),
                    SourceOption(
                        text = "Sí. Toda palabra escrita en un objeto es un nombre.",
                        why = "Los objetos también pueden tener títulos, como \"rey\" y \"reina\".",
                    ),
                    SourceOption(
                        text = "No, así que la quitamos del árbol genealógico.",
                        why = "Ella existió. Solo que no estamos seguros de su nombre.",
                    ),
                ),
            ),
        ),
    ),
    // Tres reyes sin nombre
    SourceLevel(
        contentId = "5039bc17-662f-4c09-9ceb-07e357655b6e",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "¿Qué escribimos para los dos primeros reyes?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "\"Desconocido\", y que fueron el primero y el segundo.",
                        why = "¡Correcto! Escribimos solo lo que la pista nos cuenta.",
                    ),
                    SourceOption(
                        text = "Los nombres de los primeros reyes de la otra lista.",
                        why = "Nadie sabe si son las mismas personas. Estaríamos adivinando.",
                    ),
                    SourceOption(
                        text = "Nada. Los olvidamos.",
                        why = "La lista dice que existieron. Podemos escribir que no sabemos sus nombres.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Estos tres reyes eran de la misma familia?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No lo sabemos. La lista no lo dice.",
                        why = "¡Exactamente! \"No lo sé\" puede ser la mejor respuesta.",
                    ),
                    SourceOption(
                        text = "Sí. Los reyes del mismo lugar siempre son una familia.",
                        why = "Un nuevo rey puede venir de otra familia.",
                    ),
                ),
            ),
        ),
    ),
    // Los doce reyes de Awan
    SourceLevel(
        contentId = "652bb03e-b127-4478-904c-e45a2ff18a7f",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "¿Luhishshan fue una persona real?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sí. Un texto de su época habla de él.",
                        why = "¡Correcto! Ahora tenemos dos pistas, y una de ellas es de su época.",
                    ),
                    SourceOption(
                        text = "No. La lista se escribió demasiado tarde.",
                        why = "Una lista hecha más tarde puede tener personas reales. Buscamos otras pistas.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Y los siete primeros reyes?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No podemos estar seguros, porque están solo en esta lista.",
                        why = "¡Exactamente! Una pista sobre un rey no prueba a los demás.",
                    ),
                    SourceOption(
                        text = "Eran reales, porque el octavo rey era real.",
                        why = "Cada persona necesita su propia pista.",
                    ),
                    SourceOption(
                        text = "Eran el padre y los abuelos de Luhishshan.",
                        why = "La lista no dice que fueran su familia.",
                    ),
                ),
            ),
        ),
    ),
    // Un rey que escribió sobre sí mismo
    SourceLevel(
        contentId = "bb977734-e263-42d9-9358-7d433ab55793",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "¿Qué pista nos cuenta más sobre Puzur-Inshushinak?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Los textos de su época.",
                        why = "¡Correcto! Se hicieron cuando él estaba vivo.",
                    ),
                    SourceOption(
                        text = "La lista de los doce reyes.",
                        why = "La lista se escribió mucho después.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Era hijo de Hita?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No podemos decir eso. Puede haber 180 años entre los dos.",
                        why = "¡Exactamente! Ser el siguiente en una lista no convierte a alguien en hijo.",
                    ),
                    SourceOption(
                        text = "Sí, porque está justo después de Hita en la lista.",
                        why = "Una lista muestra un orden. No muestra quién era el padre.",
                    ),
                    SourceOption(
                        text = "Sí, porque sus nombres se parecen.",
                        why = "Mira otra vez: Hita y Puzur-Inshushinak son nombres muy diferentes.",
                    ),
                ),
            ),
        ),
    ),
    // Un nombre que nadie puede leer
    SourceLevel(
        contentId = "34db93b1-a3f1-4089-a324-16df199ac5c6",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "¿Qué nombre escribimos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "\"Desconocido\", y explicamos las dos ideas.",
                        why = "¡Correcto! No elegimos un nombre sin una buena pista.",
                    ),
                    SourceOption(
                        text = "La idea más nueva.",
                        why = "Las ideas nuevas también necesitan buenas pistas.",
                    ),
                ),
            ),
            SourceStep(
                question = "290 años es menos que 900. Entonces, ¿fue un rey de verdad?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No podemos decir eso. 290 años sigue siendo imposible.",
                        why = "¡Exactamente! Un número imposible más pequeño sigue siendo imposible.",
                    ),
                    SourceOption(
                        text = "Sí. El número es menor, así que es verdad.",
                        why = "Nadie vive 290 años.",
                    ),
                    SourceOption(
                        text = "Sí, pero solo los reyes con los números más pequeños eran reales.",
                        why = "Un número pequeño no es una pista. Necesitamos objetos o textos de su época.",
                    ),
                ),
            ),
        ),
    ),
)

fun middleEastArchaeologyLevelsForLanguage(language: String): List<SourceLevel> = when (language) {
    "pt-BR" -> PtMiddleEastArchaeologyLevels
    "es-ES" -> EsMiddleEastArchaeologyLevels
    else -> EnMiddleEastArchaeologyLevels
}

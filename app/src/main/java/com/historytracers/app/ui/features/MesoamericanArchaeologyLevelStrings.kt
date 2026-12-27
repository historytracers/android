// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

// Questions, answers and explanations, written for children from 7 to 12 years old. The title and the
// clues of each level come from the smartphone JSON.

val EnMesoamericanArchaeologyLevels = listOf(
    // Kings in a Row
    SourceLevel(
        contentId = "bf3d82ee-97cd-4663-966c-1cf80c2ae478",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Was each king the son of the king before him?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. Some of them may be brothers.",
                        why = "Correct! The altar shows who ruled after whom, not who was the father of whom.",
                    ),
                    SourceOption(
                        text = "Yes. The next king is always the son.",
                        why = "A brother can also be the next king.",
                    ),
                    SourceOption(
                        text = "Yes, because there are 16 kings.",
                        why = "Counting the kings does not tell us how they were related.",
                    ),
                ),
            ),
            SourceStep(
                question = "How do we draw three brothers in a family tree?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Side by side, as children of the same father.",
                        why = "Exactly! And we write \"maybe\" when we are not sure.",
                    ),
                    SourceOption(
                        text = "One below the other, like father, son and grandson.",
                        why = "This would turn brothers into fathers and sons.",
                    ),
                    SourceOption(
                        text = "We do not draw them.",
                        why = "They were kings. We do not forget people because we have doubts.",
                    ),
                ),
            ),
        ),
    ),
    // The First King on the Altar
    SourceLevel(
        contentId = "7da70972-ff69-4706-af6c-a4bc155d6aa3",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "Did this king create the city of Copán?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. The city was already there.",
                        why = "Correct! The altar starts with the first king of this line, not with the beginning of the city.",
                    ),
                    SourceOption(
                        text = "Yes, because he is the first one on the altar.",
                        why = "Being first on a list does not mean that he created the city.",
                    ),
                    SourceOption(
                        text = "Yes, because the other kings respected him.",
                        why = "Respect shows that he was important, not that he created the city.",
                    ),
                ),
            ),
            SourceStep(
                question = "Why did later kings want to be linked to him?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "To show that they had the right to rule.",
                        why = "Exactly! Being linked to an important king made them look important too.",
                    ),
                    SourceOption(
                        text = "Because they did not know where he came from.",
                        why = "Think about what they wanted to show to other people.",
                    ),
                    SourceOption(
                        text = "Because they were all his sons.",
                        why = "Many of them lived much later, so they were not all his sons.",
                    ),
                ),
            ),
        ),
    ),
    // Why Was Altar Q Made?
    SourceLevel(
        contentId = "19bf98be-2d75-4451-82ad-47f98a303b72",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "What did Yax Pasaj want to show with the altar?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "That he was the true king, after all those kings.",
                        why = "Correct! The altar is also a message: \"I belong to this line of kings.\"",
                    ),
                    SourceOption(
                        text = "Nothing. It was only a decoration.",
                        why = "An altar with 16 kings and an offering has a message.",
                    ),
                    SourceOption(
                        text = "That he had nothing to do with the other kings.",
                        why = "It is the opposite: he is shown together with them.",
                    ),
                ),
            ),
            SourceStep(
                question = "Does the altar prove that the 16 kings were one family?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. It shows what Yax Pasaj wanted people to see.",
                        why = "Exactly! To know about the family, we need other clues.",
                    ),
                    SourceOption(
                        text = "Yes. A king never makes a mistake.",
                        why = "Kings make mistakes too, and they can choose what to tell.",
                    ),
                ),
            ),
        ),
    ),
    // Telling a Defeat in Another Way
    SourceLevel(
        contentId = "87e9a630-d5f0-4744-b55a-4fb838fe4991",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "Why did he tell the story in a different way?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "To protect the honor of Copán after the defeat.",
                        why = "Correct! It is hard to tell a story in which we lose.",
                    ),
                    SourceOption(
                        text = "Because he liked the old text as it was.",
                        why = "If he liked it, he would not change it.",
                    ),
                    SourceOption(
                        text = "Because old stairways were always replaced.",
                        why = "He changed the words, not only the stones.",
                    ),
                ),
            ),
            SourceStep(
                question = "Can we use this stairway as a clue?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Yes, and we compare it with clues from other cities.",
                        why = "Exactly! This way we know both sides of the story.",
                    ),
                    SourceOption(
                        text = "Yes, and everything on it is true, because it is carved in stone.",
                        why = "Stone lasts a long time, but a person chose the words.",
                    ),
                    SourceOption(
                        text = "No. We must forget it, because it was changed.",
                        why = "The change is also a clue: it shows what that king wanted.",
                    ),
                ),
            ),
        ),
    ),
    // A King without a Name
    SourceLevel(
        contentId = "7998d942-f6a3-40c0-892d-25c0e9471da6",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Did the ninth king exist?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Yes. The stairway says when he ruled.",
                        why = "Correct! We can know that a person existed without knowing the name.",
                    ),
                    SourceOption(
                        text = "No. A person without a name is not real.",
                        why = "He had a name. We are the ones who cannot read it.",
                    ),
                    SourceOption(
                        text = "We cannot know anything about him.",
                        why = "We know when he started and when he stopped ruling.",
                    ),
                ),
            ),
            SourceStep(
                question = "What do we write in his place in the family tree?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "\"Unknown\".",
                        why = "Exactly! It is better to say \"I do not know\" than to invent.",
                    ),
                    SourceOption(
                        text = "A name that we invent.",
                        why = "An invented name would be false information.",
                    ),
                    SourceOption(
                        text = "The name of his brother.",
                        why = "Brothers are different people, with different names.",
                    ),
                ),
            ),
        ),
    ),
    // Kings with Few Clues
    SourceLevel(
        contentId = "276b5cec-ece4-4ce1-a71e-6e361ebf997d",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Which of these kings do we know best?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "The fourth king, because he is in more places.",
                        why = "Correct! Clues from different places help us to be more sure.",
                    ),
                    SourceOption(
                        text = "The sixth king, because he is on Altar Q.",
                        why = "The altar was made much later, and he is not in any other place.",
                    ),
                    SourceOption(
                        text = "The fifth king, because he may be in another city.",
                        why = "\"May be\" is not the same as \"is\".",
                    ),
                ),
            ),
            SourceStep(
                question = "What can we say about the sixth king?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "The altar shows him, but we know very little about him.",
                        why = "Exactly! We say what we know and also what we do not know.",
                    ),
                    SourceOption(
                        text = "He did the same things as another king.",
                        why = "This would mix two people.",
                    ),
                    SourceOption(
                        text = "We can invent a beautiful story about his life.",
                        why = "A story can be beautiful and not be true.",
                    ),
                ),
            ),
        ),
    ),
    // Question Marks on the Altar
    SourceLevel(
        contentId = "073bae4c-6772-4a9d-b066-9eaf8194d847",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Does the \"?\" mean that there was no king?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. There was a king, but we cannot read his name for sure.",
                        why = "Correct! The doubt is about the name, not about the person.",
                    ),
                    SourceOption(
                        text = "Yes. The place was empty.",
                        why = "There is a person carved in every place.",
                    ),
                    SourceOption(
                        text = "Yes. Someone invented these kings.",
                        why = "No clue says this. Not knowing a name does not make a person false.",
                    ),
                ),
            ),
            SourceStep(
                question = "Are Waxaklajuun Ubaah K’awiil and 18 Rabbit two different kings?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. They are two names for the same king.",
                        why = "Exactly! One is his Maya name, and the other is a nickname used in books.",
                    ),
                    SourceOption(
                        text = "Yes. Two names are always two people.",
                        why = "A person can have a name and a nickname, and still be one person.",
                    ),
                ),
            ),
        ),
    ),
    // A King without a Stela
    SourceLevel(
        contentId = "a814fa7c-b949-4750-88db-148af58ee3b6",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "There is no stela. Does this mean that he did not exist?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. His name is on the stairway.",
                        why = "Correct! One clue is missing, but we have another one.",
                    ),
                    SourceOption(
                        text = "Yes. Every king made a stela.",
                        why = "He ruled for a short time. Maybe he did not make one, or nobody has found it yet.",
                    ),
                ),
            ),
            SourceStep(
                question = "Why do we think that the next king was his son?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Because the stairway, made soon after, shows them close together.",
                        why = "Exactly! It is a clue made close to the time when they lived.",
                    ),
                    SourceOption(
                        text = "Because he comes next on Altar Q.",
                        why = "The next king can also be a brother.",
                    ),
                    SourceOption(
                        text = "Because their names look alike.",
                        why = "Two people can have similar names and not be father and son.",
                    ),
                ),
            ),
        ),
    ),
    // Who Were the Parents of Butz’ Chan?
    SourceLevel(
        contentId = "cf9426b7-5a55-4971-96f3-56a94e83f5f0",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Was Butz’ Chan a son of Moon Jaguar?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "We do not know. Being the next king is not the same as being the son.",
                        why = "Correct! Without a clue about his parents, we leave the question open.",
                    ),
                    SourceOption(
                        text = "Yes. The next king is always the son.",
                        why = "The next king can be a brother, a cousin or another person.",
                    ),
                ),
            ),
            SourceStep(
                question = "Did Butz’ Chan exist?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Yes. There are stones made when he was king.",
                        why = "Exactly! We know that he was king, but we do not know his family.",
                    ),
                    SourceOption(
                        text = "No, because we do not know his parents.",
                        why = "We do not know the parents of many real people from the past.",
                    ),
                ),
            ),
        ),
    ),
)

val PtMesoamericanArchaeologyLevels = listOf(
    // Reis em fila
    SourceLevel(
        contentId = "bf3d82ee-97cd-4663-966c-1cf80c2ae478",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Cada rei era filho do rei anterior?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. Alguns deles podem ser irmãos.",
                        why = "Correto! O altar mostra quem governou depois de quem, e não quem era pai de quem.",
                    ),
                    SourceOption(
                        text = "Sim. O próximo rei é sempre o filho.",
                        why = "Um irmão também pode ser o próximo rei.",
                    ),
                    SourceOption(
                        text = "Sim, porque há 16 reis.",
                        why = "Contar os reis não nos diz qual era o parentesco entre eles.",
                    ),
                ),
            ),
            SourceStep(
                question = "Como desenhamos três irmãos em uma árvore genealógica?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Lado a lado, como filhos do mesmo pai.",
                        why = "Exatamente! E escrevemos \"talvez\" quando não temos certeza.",
                    ),
                    SourceOption(
                        text = "Um abaixo do outro, como pai, filho e neto.",
                        why = "Isso transformaria irmãos em pais e filhos.",
                    ),
                    SourceOption(
                        text = "Não desenhamos nenhum deles.",
                        why = "Eles foram reis. Não esquecemos as pessoas porque temos dúvidas.",
                    ),
                ),
            ),
        ),
    ),
    // O primeiro rei do altar
    SourceLevel(
        contentId = "7da70972-ff69-4706-af6c-a4bc155d6aa3",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "Este rei criou a cidade de Copán?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. A cidade já existia.",
                        why = "Correto! O altar começa com o primeiro rei desta linha, e não com o começo da cidade.",
                    ),
                    SourceOption(
                        text = "Sim, porque ele é o primeiro do altar.",
                        why = "Ser o primeiro de uma lista não significa que ele criou a cidade.",
                    ),
                    SourceOption(
                        text = "Sim, porque os outros reis o respeitavam.",
                        why = "O respeito mostra que ele era importante, e não que ele criou a cidade.",
                    ),
                ),
            ),
            SourceStep(
                question = "Por que os reis seguintes queriam estar ligados a ele?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Para mostrar que tinham o direito de governar.",
                        why = "Exatamente! Estar ligado a um rei importante fazia com que eles também parecessem importantes.",
                    ),
                    SourceOption(
                        text = "Porque não sabiam de onde ele veio.",
                        why = "Pense no que eles queriam mostrar para as outras pessoas.",
                    ),
                    SourceOption(
                        text = "Porque todos eram filhos dele.",
                        why = "Muitos viveram bem depois, então nem todos eram filhos dele.",
                    ),
                ),
            ),
        ),
    ),
    // Por que o Altar Q foi feito?
    SourceLevel(
        contentId = "19bf98be-2d75-4451-82ad-47f98a303b72",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "O que Yax Pasaj queria mostrar com o altar?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Que ele era o verdadeiro rei, depois de todos aqueles reis.",
                        why = "Correto! O altar também é uma mensagem: \"Eu pertenço a esta linha de reis.\"",
                    ),
                    SourceOption(
                        text = "Nada. Era somente um enfeite.",
                        why = "Um altar com 16 reis e uma oferenda tem uma mensagem.",
                    ),
                    SourceOption(
                        text = "Que ele não tinha nada a ver com os outros reis.",
                        why = "É o contrário: ele aparece junto com eles.",
                    ),
                ),
            ),
            SourceStep(
                question = "O altar prova que os 16 reis eram uma única família?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. Ele mostra o que Yax Pasaj queria que as pessoas vissem.",
                        why = "Exatamente! Para conhecer a família, precisamos de outras pistas.",
                    ),
                    SourceOption(
                        text = "Sim. Um rei nunca erra.",
                        why = "Os reis também erram, e podem escolher o que contar.",
                    ),
                ),
            ),
        ),
    ),
    // Contar uma derrota de outro jeito
    SourceLevel(
        contentId = "87e9a630-d5f0-4744-b55a-4fb838fe4991",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "Por que ele contou a história de outro jeito?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Para proteger a honra de Copán depois da derrota.",
                        why = "Correto! É difícil contar uma história em que nós perdemos.",
                    ),
                    SourceOption(
                        text = "Porque ele gostava do texto antigo como era.",
                        why = "Se ele gostasse, não mudaria o texto.",
                    ),
                    SourceOption(
                        text = "Porque as escadarias velhas eram sempre trocadas.",
                        why = "Ele mudou as palavras, e não somente as pedras.",
                    ),
                ),
            ),
            SourceStep(
                question = "Podemos usar esta escadaria como pista?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sim, e a comparamos com pistas de outras cidades.",
                        why = "Exatamente! Assim conhecemos os dois lados da história.",
                    ),
                    SourceOption(
                        text = "Sim, e tudo nela é verdade, porque foi esculpido em pedra.",
                        why = "A pedra dura muito tempo, mas uma pessoa escolheu as palavras.",
                    ),
                    SourceOption(
                        text = "Não. Devemos esquecê-la, porque foi mudada.",
                        why = "A mudança também é uma pista: ela mostra o que aquele rei queria.",
                    ),
                ),
            ),
        ),
    ),
    // Um rei sem nome
    SourceLevel(
        contentId = "7998d942-f6a3-40c0-892d-25c0e9471da6",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "O nono rei existiu?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sim. A escadaria diz quando ele governou.",
                        why = "Correto! Podemos saber que uma pessoa existiu sem saber o nome dela.",
                    ),
                    SourceOption(
                        text = "Não. Uma pessoa sem nome não é real.",
                        why = "Ele tinha um nome. Nós é que não conseguimos lê-lo.",
                    ),
                    SourceOption(
                        text = "Não podemos saber nada sobre ele.",
                        why = "Sabemos quando ele começou e quando parou de governar.",
                    ),
                ),
            ),
            SourceStep(
                question = "O que escrevemos no lugar dele na árvore genealógica?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "\"Desconhecido\".",
                        why = "Exatamente! É melhor dizer \"não sei\" do que inventar.",
                    ),
                    SourceOption(
                        text = "Um nome inventado por nós.",
                        why = "Um nome inventado seria uma informação falsa.",
                    ),
                    SourceOption(
                        text = "O nome do irmão dele.",
                        why = "Irmãos são pessoas diferentes, com nomes diferentes.",
                    ),
                ),
            ),
        ),
    ),
    // Reis com poucas pistas
    SourceLevel(
        contentId = "276b5cec-ece4-4ce1-a71e-6e361ebf997d",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Qual destes reis conhecemos melhor?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "O quarto rei, porque ele está em mais lugares.",
                        why = "Correto! Pistas de lugares diferentes nos ajudam a ter mais certeza.",
                    ),
                    SourceOption(
                        text = "O sexto rei, porque ele está no Altar Q.",
                        why = "O altar foi feito muito depois, e ele não está em nenhum outro lugar.",
                    ),
                    SourceOption(
                        text = "O quinto rei, porque talvez esteja em outra cidade.",
                        why = "\"Talvez esteja\" não é o mesmo que \"está\".",
                    ),
                ),
            ),
            SourceStep(
                question = "O que podemos dizer sobre o sexto rei?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "O altar o mostra, mas sabemos muito pouco sobre ele.",
                        why = "Exatamente! Dizemos o que sabemos e também o que não sabemos.",
                    ),
                    SourceOption(
                        text = "Ele fez as mesmas coisas que outro rei.",
                        why = "Isso misturaria duas pessoas.",
                    ),
                    SourceOption(
                        text = "Podemos inventar uma bela história sobre a vida dele.",
                        why = "Uma história pode ser bela e não ser verdadeira.",
                    ),
                ),
            ),
        ),
    ),
    // Pontos de interrogação no altar
    SourceLevel(
        contentId = "073bae4c-6772-4a9d-b066-9eaf8194d847",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "O \"?\" significa que não havia um rei?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. Havia um rei, mas não conseguimos ler o nome dele com certeza.",
                        why = "Correto! A dúvida é sobre o nome, e não sobre a pessoa.",
                    ),
                    SourceOption(
                        text = "Sim. O lugar estava vazio.",
                        why = "Há uma pessoa esculpida em cada lugar.",
                    ),
                    SourceOption(
                        text = "Sim. Alguém inventou estes reis.",
                        why = "Nenhuma pista diz isso. Não saber um nome não torna uma pessoa falsa.",
                    ),
                ),
            ),
            SourceStep(
                question = "Waxaklajuun Ubaah K’awiil e 18 Coelho são dois reis diferentes?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. São dois nomes do mesmo rei.",
                        why = "Exatamente! Um é o nome maia, e o outro é um apelido usado nos livros.",
                    ),
                    SourceOption(
                        text = "Sim. Dois nomes são sempre duas pessoas.",
                        why = "Uma pessoa pode ter um nome e um apelido, e continua sendo uma só.",
                    ),
                ),
            ),
        ),
    ),
    // Um rei sem estela
    SourceLevel(
        contentId = "a814fa7c-b949-4750-88db-148af58ee3b6",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Não há estela. Isso significa que ele não existiu?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. O nome dele está na escadaria.",
                        why = "Correto! Falta uma pista, mas temos outra.",
                    ),
                    SourceOption(
                        text = "Sim. Todo rei fazia uma estela.",
                        why = "Ele governou por pouco tempo. Talvez não tenha feito uma, ou ninguém a encontrou ainda.",
                    ),
                ),
            ),
            SourceStep(
                question = "Por que achamos que o rei seguinte era filho dele?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Porque a escadaria, feita pouco depois, mostra os dois próximos.",
                        why = "Exatamente! É uma pista feita perto do tempo em que eles viveram.",
                    ),
                    SourceOption(
                        text = "Porque ele vem em seguida no Altar Q.",
                        why = "O próximo rei também pode ser um irmão.",
                    ),
                    SourceOption(
                        text = "Porque os nomes deles são parecidos.",
                        why = "Duas pessoas podem ter nomes parecidos e não ser pai e filho.",
                    ),
                ),
            ),
        ),
    ),
    // Quem eram os pais de Butz’ Chan?
    SourceLevel(
        contentId = "cf9426b7-5a55-4971-96f3-56a94e83f5f0",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Butz’ Chan era filho de Lua Jaguar?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não sabemos. Ser o próximo rei não é o mesmo que ser o filho.",
                        why = "Correto! Sem uma pista sobre os pais dele, deixamos a pergunta em aberto.",
                    ),
                    SourceOption(
                        text = "Sim. O próximo rei é sempre o filho.",
                        why = "O próximo rei pode ser um irmão, um primo ou outra pessoa.",
                    ),
                ),
            ),
            SourceStep(
                question = "Butz’ Chan existiu?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sim. Há pedras feitas quando ele era rei.",
                        why = "Exatamente! Sabemos que ele foi rei, mas não conhecemos a família dele.",
                    ),
                    SourceOption(
                        text = "Não, porque não sabemos quem eram os pais dele.",
                        why = "Não conhecemos os pais de muitas pessoas reais do passado.",
                    ),
                ),
            ),
        ),
    ),
)

val EsMesoamericanArchaeologyLevels = listOf(
    // Reyes en fila
    SourceLevel(
        contentId = "bf3d82ee-97cd-4663-966c-1cf80c2ae478",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "¿Cada rey era hijo del rey anterior?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. Algunos de ellos pueden ser hermanos.",
                        why = "¡Correcto! El altar muestra quién gobernó después de quién, no quién era el padre de quién.",
                    ),
                    SourceOption(
                        text = "Sí. El siguiente rey siempre es el hijo.",
                        why = "Un hermano también puede ser el siguiente rey.",
                    ),
                    SourceOption(
                        text = "Sí, porque hay 16 reyes.",
                        why = "Contar los reyes no nos dice qué parentesco tenían.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Cómo dibujamos a tres hermanos en un árbol genealógico?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Uno al lado del otro, como hijos del mismo padre.",
                        why = "¡Exactamente! Y escribimos \"quizás\" cuando no estamos seguros.",
                    ),
                    SourceOption(
                        text = "Uno debajo del otro, como padre, hijo y nieto.",
                        why = "Esto convertiría a los hermanos en padres e hijos.",
                    ),
                    SourceOption(
                        text = "No dibujamos a ninguno.",
                        why = "Fueron reyes. No olvidamos a las personas porque tenemos dudas.",
                    ),
                ),
            ),
        ),
    ),
    // El primer rey del altar
    SourceLevel(
        contentId = "7da70972-ff69-4706-af6c-a4bc155d6aa3",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "¿Este rey creó la ciudad de Copán?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. La ciudad ya existía.",
                        why = "¡Correcto! El altar empieza con el primer rey de esta línea, no con el comienzo de la ciudad.",
                    ),
                    SourceOption(
                        text = "Sí, porque es el primero del altar.",
                        why = "Ser el primero de una lista no significa que creó la ciudad.",
                    ),
                    SourceOption(
                        text = "Sí, porque los otros reyes lo respetaban.",
                        why = "El respeto muestra que era importante, no que creó la ciudad.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Por qué los reyes siguientes querían estar unidos a él?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Para mostrar que tenían derecho a gobernar.",
                        why = "¡Exactamente! Estar unidos a un rey importante hacía que ellos también parecieran importantes.",
                    ),
                    SourceOption(
                        text = "Porque no sabían de dónde venía.",
                        why = "Piensa en lo que querían mostrar a las otras personas.",
                    ),
                    SourceOption(
                        text = "Porque todos eran sus hijos.",
                        why = "Muchos vivieron mucho después, así que no todos eran sus hijos.",
                    ),
                ),
            ),
        ),
    ),
    // ¿Por qué se hizo el Altar Q?
    SourceLevel(
        contentId = "19bf98be-2d75-4451-82ad-47f98a303b72",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "¿Qué quería mostrar Yax Pasaj con el altar?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Que él era el verdadero rey, después de todos aquellos reyes.",
                        why = "¡Correcto! El altar también es un mensaje: \"Yo pertenezco a esta línea de reyes.\"",
                    ),
                    SourceOption(
                        text = "Nada. Era solo un adorno.",
                        why = "Un altar con 16 reyes y una ofrenda tiene un mensaje.",
                    ),
                    SourceOption(
                        text = "Que no tenía nada que ver con los otros reyes.",
                        why = "Es lo contrario: aparece junto a ellos.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿El altar prueba que los 16 reyes eran una sola familia?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. Muestra lo que Yax Pasaj quería que la gente viera.",
                        why = "¡Exactamente! Para conocer a la familia necesitamos otras pistas.",
                    ),
                    SourceOption(
                        text = "Sí. Un rey nunca se equivoca.",
                        why = "Los reyes también se equivocan, y pueden elegir qué contar.",
                    ),
                ),
            ),
        ),
    ),
    // Contar una derrota de otra manera
    SourceLevel(
        contentId = "87e9a630-d5f0-4744-b55a-4fb838fe4991",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "¿Por qué contó la historia de otra manera?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Para proteger el honor de Copán después de la derrota.",
                        why = "¡Correcto! Es difícil contar una historia en la que perdemos.",
                    ),
                    SourceOption(
                        text = "Porque le gustaba el texto antiguo como estaba.",
                        why = "Si le gustara, no lo cambiaría.",
                    ),
                    SourceOption(
                        text = "Porque las escaleras viejas siempre se cambiaban.",
                        why = "Cambió las palabras, no solo las piedras.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Podemos usar esta escalera como pista?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sí, y la comparamos con pistas de otras ciudades.",
                        why = "¡Exactamente! Así conocemos los dos lados de la historia.",
                    ),
                    SourceOption(
                        text = "Sí, y todo en ella es verdad, porque está esculpido en piedra.",
                        why = "La piedra dura mucho tiempo, pero una persona eligió las palabras.",
                    ),
                    SourceOption(
                        text = "No. Debemos olvidarla, porque la cambiaron.",
                        why = "El cambio también es una pista: muestra lo que quería aquel rey.",
                    ),
                ),
            ),
        ),
    ),
    // Un rey sin nombre
    SourceLevel(
        contentId = "7998d942-f6a3-40c0-892d-25c0e9471da6",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "¿Existió el noveno rey?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sí. La escalera dice cuándo gobernó.",
                        why = "¡Correcto! Podemos saber que una persona existió sin saber su nombre.",
                    ),
                    SourceOption(
                        text = "No. Una persona sin nombre no es real.",
                        why = "Él tenía un nombre. Somos nosotros quienes no podemos leerlo.",
                    ),
                    SourceOption(
                        text = "No podemos saber nada sobre él.",
                        why = "Sabemos cuándo empezó y cuándo dejó de gobernar.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Qué escribimos en su lugar en el árbol genealógico?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "\"Desconocido\".",
                        why = "¡Exactamente! Es mejor decir \"no lo sé\" que inventar.",
                    ),
                    SourceOption(
                        text = "Un nombre inventado por nosotros.",
                        why = "Un nombre inventado sería una información falsa.",
                    ),
                    SourceOption(
                        text = "El nombre de su hermano.",
                        why = "Los hermanos son personas diferentes, con nombres diferentes.",
                    ),
                ),
            ),
        ),
    ),
    // Reyes con pocas pistas
    SourceLevel(
        contentId = "276b5cec-ece4-4ce1-a71e-6e361ebf997d",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "¿A cuál de estos reyes conocemos mejor?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Al cuarto rey, porque está en más lugares.",
                        why = "¡Correcto! Las pistas de lugares diferentes nos ayudan a estar más seguros.",
                    ),
                    SourceOption(
                        text = "Al sexto rey, porque está en el Altar Q.",
                        why = "El altar se hizo mucho después, y él no está en ningún otro lugar.",
                    ),
                    SourceOption(
                        text = "Al quinto rey, porque quizás está en otra ciudad.",
                        why = "\"Quizás está\" no es lo mismo que \"está\".",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Qué podemos decir sobre el sexto rey?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "El altar lo muestra, pero sabemos muy poco sobre él.",
                        why = "¡Exactamente! Decimos lo que sabemos y también lo que no sabemos.",
                    ),
                    SourceOption(
                        text = "Hizo las mismas cosas que otro rey.",
                        why = "Esto mezclaría a dos personas.",
                    ),
                    SourceOption(
                        text = "Podemos inventar una bonita historia sobre su vida.",
                        why = "Una historia puede ser bonita y no ser verdadera.",
                    ),
                ),
            ),
        ),
    ),
    // Signos de interrogación en el altar
    SourceLevel(
        contentId = "073bae4c-6772-4a9d-b066-9eaf8194d847",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "¿El \"?\" significa que no había un rey?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. Había un rey, pero no podemos leer su nombre con seguridad.",
                        why = "¡Correcto! La duda es sobre el nombre, no sobre la persona.",
                    ),
                    SourceOption(
                        text = "Sí. El lugar estaba vacío.",
                        why = "Hay una persona esculpida en cada lugar.",
                    ),
                    SourceOption(
                        text = "Sí. Alguien inventó a estos reyes.",
                        why = "Ninguna pista dice esto. No saber un nombre no hace falsa a una persona.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Waxaklajuun Ubaah K’awiil y 18 Conejo son dos reyes diferentes?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. Son dos nombres del mismo rey.",
                        why = "¡Exactamente! Uno es su nombre maya, y el otro es un apodo usado en los libros.",
                    ),
                    SourceOption(
                        text = "Sí. Dos nombres son siempre dos personas.",
                        why = "Una persona puede tener un nombre y un apodo, y sigue siendo una sola.",
                    ),
                ),
            ),
        ),
    ),
    // Un rey sin estela
    SourceLevel(
        contentId = "a814fa7c-b949-4750-88db-148af58ee3b6",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "No hay estela. ¿Esto significa que no existió?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. Su nombre está en la escalera.",
                        why = "¡Correcto! Falta una pista, pero tenemos otra.",
                    ),
                    SourceOption(
                        text = "Sí. Todos los reyes hacían una estela.",
                        why = "Gobernó poco tiempo. Quizás no hizo una, o nadie la ha encontrado todavía.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Por qué creemos que el rey siguiente era su hijo?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Porque la escalera, hecha poco después, los muestra cerca.",
                        why = "¡Exactamente! Es una pista hecha cerca del tiempo en que vivieron.",
                    ),
                    SourceOption(
                        text = "Porque es el siguiente en el Altar Q.",
                        why = "El siguiente rey también puede ser un hermano.",
                    ),
                    SourceOption(
                        text = "Porque sus nombres se parecen.",
                        why = "Dos personas pueden tener nombres parecidos y no ser padre e hijo.",
                    ),
                ),
            ),
        ),
    ),
    // ¿Quiénes eran los padres de Butz’ Chan?
    SourceLevel(
        contentId = "cf9426b7-5a55-4971-96f3-56a94e83f5f0",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "¿Butz’ Chan era hijo de Luna Jaguar?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No lo sabemos. Ser el siguiente rey no es lo mismo que ser el hijo.",
                        why = "¡Correcto! Sin una pista sobre sus padres, dejamos la pregunta abierta.",
                    ),
                    SourceOption(
                        text = "Sí. El siguiente rey siempre es el hijo.",
                        why = "El siguiente rey puede ser un hermano, un primo u otra persona.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Existió Butz’ Chan?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sí. Hay piedras hechas cuando él era rey.",
                        why = "¡Exactamente! Sabemos que fue rey, pero no conocemos a su familia.",
                    ),
                    SourceOption(
                        text = "No, porque no sabemos quiénes eran sus padres.",
                        why = "No conocemos a los padres de muchas personas reales del pasado.",
                    ),
                ),
            ),
        ),
    ),
)

fun mesoamericanArchaeologyLevelsForLanguage(language: String): List<SourceLevel> = when (language) {
    "pt-BR" -> PtMesoamericanArchaeologyLevels
    "es-ES" -> EsMesoamericanArchaeologyLevels
    else -> EnMesoamericanArchaeologyLevels
}

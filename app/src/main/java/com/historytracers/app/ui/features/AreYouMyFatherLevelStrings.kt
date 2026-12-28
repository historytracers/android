// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

// Questions, answers and explanations about the Maia family, written for children from 7 to 12 years
// old. The title and the clues of each level come from the smartphone JSON.

val EnAreYouMyFatherLevels = listOf(
    // The Son of a King?
    SourceLevel(
        contentId = "60ad99fd-57db-4c3d-af6e-d9d88af2a677",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "What was the name of his father, according to the older documents?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Lovesendo.",
                        why = "Correct! The books changed his last name, and this gave him another father: a king!",
                    ),
                    SourceOption(
                        text = "Ramiro, because he was a king.",
                        why = "A famous father is not a better clue. The older documents do not say Ramires.",
                    ),
                    SourceOption(
                        text = "Aboazar.",
                        why = "Aboazar is his own name. Look for the clue in Lovesendes.",
                    ),
                ),
            ),
            SourceStep(
                question = "Someone had an idea: maybe Lovesendo was a son of the king. Can we be sure?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. No old document says this.",
                        why = "Exactly! It is only an idea to connect the family with the king.",
                    ),
                    SourceOption(
                        text = "Yes, because the names fit well.",
                        why = "The idea was created to make the names fit. This is not proof.",
                    ),
                    SourceOption(
                        text = "No, and Aboazar did not exist either.",
                        why = "Old documents remember Aboazar. We only have doubts about his family.",
                    ),
                ),
            ),
        ),
    ),
    // The Last Day of a Hero
    SourceLevel(
        contentId = "838cf399-c3d9-4a59-9214-f533a6cd7264",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "Why would someone tell a story like this?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "To make the family look brave and important.",
                        why = "Correct! Everybody remembers a story about a very old hero.",
                    ),
                    SourceOption(
                        text = "To teach us the age of Gonçalo.",
                        why = "The books do not even agree about his age.",
                    ),
                    SourceOption(
                        text = "To make people forget Gonçalo.",
                        why = "It is the opposite: a story like this makes him famous.",
                    ),
                ),
            ),
            SourceStep(
                question = "Was Gonçalo a real person?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Yes, but the story about the battles may be invented.",
                        why = "Exactly! A real person can have an invented story.",
                    ),
                    SourceOption(
                        text = "No. Everything about him was invented.",
                        why = "The document from his time tells us that he existed.",
                    ),
                    SourceOption(
                        text = "Yes, so the story about the battles is true too.",
                        why = "A person can be real, and a story about this person can be false.",
                    ),
                ),
            ),
        ),
    ),
    // Grandmother's Name
    SourceLevel(
        contentId = "ce55003f-b3bd-4871-9142-d89d70a3c013",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Who was the father of Unisco?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sisnando.",
                        why = "Correct! A document written when she was alive says it.",
                    ),
                    SourceOption(
                        text = "Soeiro.",
                        why = "Soeiro was her grandson.",
                    ),
                    SourceOption(
                        text = "Rodrigo.",
                        why = "This clue is in the name of Mecia Rodrigues, who is another person.",
                    ),
                ),
            ),
            SourceStep(
                question = "How do we know that Unisco was the grandmother of Soeiro?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "He wrote it himself.",
                        why = "Exactly! A grandson is a very good clue about his own grandmother.",
                    ),
                    SourceOption(
                        text = "The later books say it.",
                        why = "The later books have other names, not Unisco.",
                    ),
                    SourceOption(
                        text = "Their names sound alike.",
                        why = "Names that sound alike do not make a family.",
                    ),
                ),
            ),
        ),
    ),
    // When Was the Gift Made?
    SourceLevel(
        contentId = "99346376-cd11-4348-927f-568859d340c3",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Which date is the better choice?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "<htdate1>, the date in the document.",
                        why = "Correct! The document is about the gift itself, and the books came much later.",
                    ),
                    SourceOption(
                        text = "<htdate0>, because two books say it.",
                        why = "One book may have copied the other. Two late books are not two witnesses.",
                    ),
                    SourceOption(
                        text = "A date in the middle of the two.",
                        why = "No clue has this date. We would be inventing it.",
                    ),
                ),
            ),
            SourceStep(
                question = "The document is a copy. What do we do?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "We use it, and we say that it is a copy.",
                        why = "Exactly! A copy can help us, but it can also have mistakes.",
                    ),
                    SourceOption(
                        text = "We throw it away.",
                        why = "Then we would lose the best clue that we have.",
                    ),
                    SourceOption(
                        text = "We say that it is the first paper.",
                        why = "This would not be true. A good detective does not hide anything.",
                    ),
                ),
            ),
        ),
    ),
    // One Document, Two Copies
    SourceLevel(
        contentId = "c1b77e39-7810-44b5-9798-49c95b3ac67e",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "What do the two copies teach us?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Old papers can be false too, so we must check them.",
                        why = "Correct! Experts compare the words, the dates and the names.",
                    ),
                    SourceOption(
                        text = "All old papers are false.",
                        why = "One of the copies was good. A false paper does not make the others false.",
                    ),
                    SourceOption(
                        text = "We can choose the copy that we like more.",
                        why = "We choose with clues, not with what we like.",
                    ),
                ),
            ),
            SourceStep(
                question = "Does the good copy prove that Paio was a son of Soeiro Mendes?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. His father was a Soeiro, but maybe not this one.",
                        why = "Exactly! Many men had the same name, so we need more clues.",
                    ),
                    SourceOption(
                        text = "Yes, because both names are on the same paper.",
                        why = "People who are not family can be on the same paper.",
                    ),
                    SourceOption(
                        text = "Yes, because Soares means child of Soeiro.",
                        why = "This is a good clue, but there was more than one Soeiro.",
                    ),
                ),
            ),
        ),
    ),
    // Leonor and Her Sister
    SourceLevel(
        contentId = "28f88858-14cf-444d-aed0-9ae709ff7019",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "What is strange in this story?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Dórdia would be the wife of her sister's great-grandson.",
                        why = "Correct! She would be much older than him. The ages do not fit.",
                    ),
                    SourceOption(
                        text = "Both sisters had a husband.",
                        why = "Two sisters can each have a husband. This is not strange.",
                    ),
                    SourceOption(
                        text = "Leonor had a sister.",
                        why = "Many people have sisters. Think about their ages.",
                    ),
                ),
            ),
            SourceStep(
                question = "A writer had an idea: maybe Leonor was a daughter of another man with the same name. How do we use this idea?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "We say that it is an idea, and we look for more clues.",
                        why = "Exactly! A good idea still needs to be checked.",
                    ),
                    SourceOption(
                        text = "We say that it is true, because it is clever.",
                        why = "A clever idea can be wrong too.",
                    ),
                    SourceOption(
                        text = "We never talk about it.",
                        why = "We can talk about it, if we say that we are not sure.",
                    ),
                ),
            ),
        ),
    ),
    // Another Wife?
    SourceLevel(
        contentId = "69f4c45d-8d02-41e3-bbdf-7760f1e1b3f9",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "What can we say about Teresa?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Maybe she was another wife of Pedro.",
                        why = "Correct! We write \"maybe\", and we say who told us about her.",
                    ),
                    SourceOption(
                        text = "She did not exist, because the books do not have her name.",
                        why = "Books can forget people, and women were forgotten many times.",
                    ),
                    SourceOption(
                        text = "She and Elvira were the same person.",
                        why = "They have different names, and no clue says this.",
                    ),
                ),
            ),
            SourceStep(
                question = "Why must we be careful with what the villagers said?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "They spoke many years later, and people can forget.",
                        why = "Exactly! It is a good clue, but our memory is not perfect.",
                    ),
                    SourceOption(
                        text = "Villagers never tell the truth.",
                        why = "Anyone can tell the truth. The problem is the time that had passed.",
                    ),
                    SourceOption(
                        text = "The king did not want to know anything.",
                        why = "It was the king who sent people to ask the questions.",
                    ),
                ),
            ),
        ),
    ),
    // A Daughter with the Wrong Name
    SourceLevel(
        contentId = "4713b5e1-1130-4432-82b4-31c775888bb1",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "What is wrong in the first book?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "A daughter of Mem would be Maria Mendes, not Maria Soares.",
                        why = "Correct! The name itself warns us about the mistake.",
                    ),
                    SourceOption(
                        text = "Nobody was called Maria at that time.",
                        why = "Many women were called Maria.",
                    ),
                    SourceOption(
                        text = "Mem could not have daughters.",
                        why = "No clue says this. Look at the last names.",
                    ),
                ),
            ),
            SourceStep(
                question = "Are we sure now that Soeiro Mendes was her father?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Not yet. The name fits, but many men were called Soeiro.",
                        why = "Exactly! It is a better answer, but we still need more clues.",
                    ),
                    SourceOption(
                        text = "Yes, because the name fits.",
                        why = "The name helps, but it can fit other men too.",
                    ),
                    SourceOption(
                        text = "Yes, because an old book says it.",
                        why = "The first book is old too, and it has a mistake.",
                    ),
                ),
            ),
        ),
    ),
    // Three Generations
    SourceLevel(
        contentId = "d7c195a7-9778-4812-b2ae-a25a1f6c8dd0",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Who were the parents of Toda?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Ermígio and Vivili.",
                        why = "Correct! Her own document says it.",
                    ),
                    SourceOption(
                        text = "Egas and Gotinha.",
                        why = "This book was written more than 600 years later. Her document says something else.",
                    ),
                    SourceOption(
                        text = "Ermígio and Gotinha.",
                        why = "Mixing the two clues creates a couple that nobody wrote about.",
                    ),
                ),
            ),
            SourceStep(
                question = "Viegas means child of Egas. What was the name of the father of Gomes?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Egas.",
                        why = "Exactly! Now we know the grandparents, the parents and the son: three generations.",
                    ),
                    SourceOption(
                        text = "Gomes.",
                        why = "Gomes is the son. Look for the clue in his last name.",
                    ),
                    SourceOption(
                        text = "Ermígio.",
                        why = "Ermígio was the father of Toda, so he was the grandfather of Gomes.",
                    ),
                ),
            ),
        ),
    ),
)

val PtAreYouMyFatherLevels = listOf(
    // O filho de um rei?
    SourceLevel(
        contentId = "60ad99fd-57db-4c3d-af6e-d9d88af2a677",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Qual era o nome do pai dele, segundo os documentos mais antigos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Lovesendo.",
                        why = "Correto! Os livros mudaram o sobrenome dele, e assim ele ganhou outro pai: um rei!",
                    ),
                    SourceOption(
                        text = "Ramiro, porque ele era um rei.",
                        why = "Um pai famoso não é uma pista melhor. Os documentos mais antigos não dizem Ramires.",
                    ),
                    SourceOption(
                        text = "Aboazar.",
                        why = "Aboazar é o nome dele mesmo. Procure a pista em Lovesendes.",
                    ),
                ),
            ),
            SourceStep(
                question = "Alguém teve uma ideia: talvez Lovesendo fosse filho do rei. Podemos ter certeza?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. Nenhum documento antigo diz isso.",
                        why = "Exatamente! É só uma ideia para ligar a família ao rei.",
                    ),
                    SourceOption(
                        text = "Sim, porque os nomes combinam bem.",
                        why = "A ideia foi criada para os nomes combinarem. Isso não é uma prova.",
                    ),
                    SourceOption(
                        text = "Não, e Aboazar também não existiu.",
                        why = "Documentos antigos se lembram de Aboazar. Só temos dúvidas sobre a família dele.",
                    ),
                ),
            ),
        ),
    ),
    // O último dia de um herói
    SourceLevel(
        contentId = "838cf399-c3d9-4a59-9214-f533a6cd7264",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "Por que alguém contaria uma história assim?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Para a família parecer corajosa e importante.",
                        why = "Correto! Todo mundo se lembra da história de um herói bem velhinho.",
                    ),
                    SourceOption(
                        text = "Para nos ensinar a idade de Gonçalo.",
                        why = "Os livros nem concordam sobre a idade dele.",
                    ),
                    SourceOption(
                        text = "Para as pessoas esquecerem Gonçalo.",
                        why = "É o contrário: uma história assim deixa Gonçalo famoso.",
                    ),
                ),
            ),
            SourceStep(
                question = "Gonçalo foi uma pessoa real?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sim, mas a história das batalhas pode ser inventada.",
                        why = "Exatamente! Uma pessoa real pode ter uma história inventada.",
                    ),
                    SourceOption(
                        text = "Não. Tudo sobre ele foi inventado.",
                        why = "O documento do tempo dele nos conta que ele existiu.",
                    ),
                    SourceOption(
                        text = "Sim, então a história das batalhas também é verdadeira.",
                        why = "Uma pessoa pode ser real, e uma história sobre ela pode ser falsa.",
                    ),
                ),
            ),
        ),
    ),
    // O nome da avó
    SourceLevel(
        contentId = "ce55003f-b3bd-4871-9142-d89d70a3c013",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Quem era o pai de Unisco?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sisnando.",
                        why = "Correto! Um documento escrito quando ela estava viva diz isso.",
                    ),
                    SourceOption(
                        text = "Soeiro.",
                        why = "Soeiro era neto dela.",
                    ),
                    SourceOption(
                        text = "Rodrigo.",
                        why = "Esta pista está no nome de Mecia Rodrigues, que é outra pessoa.",
                    ),
                ),
            ),
            SourceStep(
                question = "Como sabemos que Unisco era avó de Soeiro?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Ele mesmo escreveu isso.",
                        why = "Exatamente! Um neto é uma ótima pista sobre a própria avó.",
                    ),
                    SourceOption(
                        text = "Os livros mais novos dizem isso.",
                        why = "Os livros mais novos têm outros nomes, e não Unisco.",
                    ),
                    SourceOption(
                        text = "Os nomes deles são parecidos.",
                        why = "Nomes parecidos não formam uma família.",
                    ),
                ),
            ),
        ),
    ),
    // Quando a doação foi feita?
    SourceLevel(
        contentId = "99346376-cd11-4348-927f-568859d340c3",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "Qual data é a melhor escolha?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "<htdate1>, a data do documento.",
                        why = "Correto! O documento é sobre a própria doação, e os livros vieram muito depois.",
                    ),
                    SourceOption(
                        text = "<htdate0>, porque dois livros dizem isso.",
                        why = "Um livro pode ter copiado o outro. Dois livros escritos muito depois não são duas testemunhas.",
                    ),
                    SourceOption(
                        text = "Uma data no meio das duas.",
                        why = "Nenhuma pista tem esta data. Nós a estaríamos inventando.",
                    ),
                ),
            ),
            SourceStep(
                question = "O documento é uma cópia. O que fazemos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Usamos a cópia, e dizemos que é uma cópia.",
                        why = "Exatamente! Uma cópia pode nos ajudar, mas também pode ter erros.",
                    ),
                    SourceOption(
                        text = "Jogamos a cópia fora.",
                        why = "Assim perderíamos a melhor pista que temos.",
                    ),
                    SourceOption(
                        text = "Dizemos que é o primeiro papel.",
                        why = "Isso não seria verdade. Um bom detetive não esconde nada.",
                    ),
                ),
            ),
        ),
    ),
    // Um documento, duas cópias
    SourceLevel(
        contentId = "c1b77e39-7810-44b5-9798-49c95b3ac67e",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "O que as duas cópias nos ensinam?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Papéis antigos também podem ser falsos, então devemos verificar.",
                        why = "Correto! Os especialistas comparam as palavras, as datas e os nomes.",
                    ),
                    SourceOption(
                        text = "Todos os papéis antigos são falsos.",
                        why = "Uma das cópias era boa. Um papel falso não torna os outros falsos.",
                    ),
                    SourceOption(
                        text = "Podemos escolher a cópia de que gostamos mais.",
                        why = "Escolhemos com pistas, e não pelo nosso gosto.",
                    ),
                ),
            ),
            SourceStep(
                question = "A cópia boa prova que Paio era filho de Soeiro Mendes?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Não. O pai dele era um Soeiro, mas talvez não este.",
                        why = "Exatamente! Muitos homens tinham o mesmo nome, então precisamos de mais pistas.",
                    ),
                    SourceOption(
                        text = "Sim, porque os dois nomes estão no mesmo papel.",
                        why = "Pessoas que não são da mesma família podem estar no mesmo papel.",
                    ),
                    SourceOption(
                        text = "Sim, porque Soares quer dizer filho de Soeiro.",
                        why = "É uma boa pista, mas havia mais de um Soeiro.",
                    ),
                ),
            ),
        ),
    ),
    // Leonor e sua irmã
    SourceLevel(
        contentId = "28f88858-14cf-444d-aed0-9ae709ff7019",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "O que é estranho nesta história?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Dórdia seria a esposa do bisneto da sua irmã.",
                        why = "Correto! Ela seria muito mais velha do que ele. As idades não combinam.",
                    ),
                    SourceOption(
                        text = "Duas irmãs se casaram.",
                        why = "Duas irmãs podem se casar, cada uma com o seu marido. Isso não é estranho.",
                    ),
                    SourceOption(
                        text = "Leonor tinha uma irmã.",
                        why = "Muitas pessoas têm irmãs. Pense nas idades delas.",
                    ),
                ),
            ),
            SourceStep(
                question = "Um escritor teve uma ideia: talvez Leonor fosse filha de outro homem com o mesmo nome. Como usamos esta ideia?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Dizemos que é uma ideia, e procuramos mais pistas.",
                        why = "Exatamente! Uma boa ideia ainda precisa ser verificada.",
                    ),
                    SourceOption(
                        text = "Dizemos que é verdade, porque é uma ideia inteligente.",
                        why = "Uma ideia inteligente também pode estar errada.",
                    ),
                    SourceOption(
                        text = "Nunca falamos dela.",
                        why = "Podemos falar dela, se dissermos que não temos certeza.",
                    ),
                ),
            ),
        ),
    ),
    // Outra esposa?
    SourceLevel(
        contentId = "69f4c45d-8d02-41e3-bbdf-7760f1e1b3f9",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "O que podemos dizer sobre Teresa?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Talvez ela tenha sido outra esposa de Pedro.",
                        why = "Correto! Escrevemos \"talvez\", e dizemos quem nos contou sobre ela.",
                    ),
                    SourceOption(
                        text = "Ela não existiu, porque os livros não têm o nome dela.",
                        why = "Os livros podem esquecer pessoas, e as mulheres foram esquecidas muitas vezes.",
                    ),
                    SourceOption(
                        text = "Ela e Elvira eram a mesma pessoa.",
                        why = "Elas têm nomes diferentes, e nenhuma pista diz isso.",
                    ),
                ),
            ),
            SourceStep(
                question = "Por que devemos ter cuidado com o que os moradores disseram?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Eles falaram muitos anos depois, e as pessoas podem esquecer.",
                        why = "Exatamente! É uma boa pista, mas a nossa memória não é perfeita.",
                    ),
                    SourceOption(
                        text = "Moradores de aldeias nunca dizem a verdade.",
                        why = "Qualquer pessoa pode dizer a verdade. O problema é o tempo que tinha passado.",
                    ),
                    SourceOption(
                        text = "O rei não queria saber de nada.",
                        why = "Foi o rei quem mandou fazer as perguntas.",
                    ),
                ),
            ),
        ),
    ),
    // Uma filha com o nome errado
    SourceLevel(
        contentId = "4713b5e1-1130-4432-82b4-31c775888bb1",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "O que está errado no primeiro livro?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Uma filha de Mem seria Maria Mendes, e não Maria Soares.",
                        why = "Correto! O próprio nome nos avisa do erro.",
                    ),
                    SourceOption(
                        text = "Ninguém se chamava Maria naquele tempo.",
                        why = "Muitas mulheres se chamavam Maria.",
                    ),
                    SourceOption(
                        text = "Mem não podia ter filhas.",
                        why = "Nenhuma pista diz isso. Olhe para os sobrenomes.",
                    ),
                ),
            ),
            SourceStep(
                question = "Agora temos certeza de que Soeiro Mendes era o pai dela?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Ainda não. O nome combina, mas muitos homens se chamavam Soeiro.",
                        why = "Exatamente! É uma resposta melhor, mas ainda precisamos de mais pistas.",
                    ),
                    SourceOption(
                        text = "Sim, porque o nome combina.",
                        why = "O nome ajuda, mas pode combinar com outros homens também.",
                    ),
                    SourceOption(
                        text = "Sim, porque um livro antigo diz isso.",
                        why = "O primeiro livro também é antigo, e tem um erro.",
                    ),
                ),
            ),
        ),
    ),
    // Três gerações
    SourceLevel(
        contentId = "d7c195a7-9778-4812-b2ae-a25a1f6c8dd0",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "Quem eram os pais de Toda?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Ermígio e Vivili.",
                        why = "Correto! O próprio documento dela diz isso.",
                    ),
                    SourceOption(
                        text = "Egas e Gotinha.",
                        why = "Este livro foi escrito mais de 600 anos depois. O documento dela diz outra coisa.",
                    ),
                    SourceOption(
                        text = "Ermígio e Gotinha.",
                        why = "Misturar as duas pistas cria um casal que ninguém escreveu.",
                    ),
                ),
            ),
            SourceStep(
                question = "Viegas quer dizer filho de Egas. Qual era o nome do pai de Gomes?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Egas.",
                        why = "Exatamente! Agora conhecemos os avós, os pais e o filho: três gerações.",
                    ),
                    SourceOption(
                        text = "Gomes.",
                        why = "Gomes é o filho. Procure a pista no sobrenome dele.",
                    ),
                    SourceOption(
                        text = "Ermígio.",
                        why = "Ermígio era o pai de Toda, então era o avô de Gomes.",
                    ),
                ),
            ),
        ),
    ),
)

val EsAreYouMyFatherLevels = listOf(
    // ¿El hijo de un rey?
    SourceLevel(
        contentId = "60ad99fd-57db-4c3d-af6e-d9d88af2a677",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "¿Cómo se llamaba su padre, según los documentos más antiguos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Lovesendo.",
                        why = "¡Correcto! Los libros cambiaron su apellido, y así le dieron otro padre: ¡un rey!",
                    ),
                    SourceOption(
                        text = "Ramiro, porque era un rey.",
                        why = "Un padre famoso no es una pista mejor. Los documentos más antiguos no dicen Ramires.",
                    ),
                    SourceOption(
                        text = "Aboazar.",
                        why = "Aboazar es su propio nombre. Busca la pista en Lovesendes.",
                    ),
                ),
            ),
            SourceStep(
                question = "Alguien tuvo una idea: quizá Lovesendo era hijo del rey. ¿Podemos estar seguros?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. Ningún documento antiguo lo dice.",
                        why = "¡Exacto! Es solo una idea para unir a la familia con el rey.",
                    ),
                    SourceOption(
                        text = "Sí, porque los nombres encajan bien.",
                        why = "La idea se creó para que los nombres encajaran. Eso no es una prueba.",
                    ),
                    SourceOption(
                        text = "No, y Aboazar tampoco existió.",
                        why = "Documentos antiguos recuerdan a Aboazar. Solo tenemos dudas sobre su familia.",
                    ),
                ),
            ),
        ),
    ),
    // El último día de un héroe
    SourceLevel(
        contentId = "838cf399-c3d9-4a59-9214-f533a6cd7264",
        kind = "wish",
        steps = listOf(
            SourceStep(
                question = "¿Por qué alguien contaría una historia así?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Para que la familia pareciera valiente e importante.",
                        why = "¡Correcto! Todos recuerdan la historia de un héroe muy viejo.",
                    ),
                    SourceOption(
                        text = "Para enseñarnos la edad de Gonçalo.",
                        why = "Los libros ni siquiera están de acuerdo sobre su edad.",
                    ),
                    SourceOption(
                        text = "Para que la gente olvidara a Gonçalo.",
                        why = "Es lo contrario: una historia así lo hace famoso.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Gonçalo fue una persona real?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sí, pero la historia de las batallas puede ser inventada.",
                        why = "¡Exacto! Una persona real puede tener una historia inventada.",
                    ),
                    SourceOption(
                        text = "No. Todo sobre él fue inventado.",
                        why = "El documento de su época nos cuenta que existió.",
                    ),
                    SourceOption(
                        text = "Sí, así que la historia de las batallas también es verdadera.",
                        why = "Una persona puede ser real, y una historia sobre ella puede ser falsa.",
                    ),
                ),
            ),
        ),
    ),
    // El nombre de la abuela
    SourceLevel(
        contentId = "ce55003f-b3bd-4871-9142-d89d70a3c013",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "¿Quién era el padre de Unisco?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Sisnando.",
                        why = "¡Correcto! Lo dice un documento escrito cuando ella estaba viva.",
                    ),
                    SourceOption(
                        text = "Soeiro.",
                        why = "Soeiro era su nieto.",
                    ),
                    SourceOption(
                        text = "Rodrigo.",
                        why = "Esta pista está en el nombre de Mecia Rodrigues, que es otra persona.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Cómo sabemos que Unisco era la abuela de Soeiro?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Él mismo lo escribió.",
                        why = "¡Exacto! Un nieto es una muy buena pista sobre su propia abuela.",
                    ),
                    SourceOption(
                        text = "Lo dicen los libros posteriores.",
                        why = "Los libros posteriores tienen otros nombres, no Unisco.",
                    ),
                    SourceOption(
                        text = "Sus nombres se parecen.",
                        why = "Los nombres parecidos no forman una familia.",
                    ),
                ),
            ),
        ),
    ),
    // ¿Cuándo se hizo la donación?
    SourceLevel(
        contentId = "99346376-cd11-4348-927f-568859d340c3",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "¿Qué fecha es la mejor opción?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "<htdate1>, la fecha del documento.",
                        why = "¡Correcto! El documento trata de la propia donación, y los libros llegaron mucho después.",
                    ),
                    SourceOption(
                        text = "<htdate0>, porque lo dicen dos libros.",
                        why = "Un libro pudo copiar al otro. Dos libros escritos mucho después no son dos testigos.",
                    ),
                    SourceOption(
                        text = "Una fecha en medio de las dos.",
                        why = "Ninguna pista tiene esta fecha. La estaríamos inventando.",
                    ),
                ),
            ),
            SourceStep(
                question = "El documento es una copia. ¿Qué hacemos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "La usamos, y decimos que es una copia.",
                        why = "¡Exacto! Una copia puede ayudarnos, pero también puede tener errores.",
                    ),
                    SourceOption(
                        text = "La tiramos.",
                        why = "Entonces perderíamos la mejor pista que tenemos.",
                    ),
                    SourceOption(
                        text = "Decimos que es el primer papel.",
                        why = "Eso no sería verdad. Un buen detective no esconde nada.",
                    ),
                ),
            ),
        ),
    ),
    // Un documento, dos copias
    SourceLevel(
        contentId = "c1b77e39-7810-44b5-9798-49c95b3ac67e",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "¿Qué nos enseñan las dos copias?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Los papeles antiguos también pueden ser falsos, así que hay que revisarlos.",
                        why = "¡Correcto! Los expertos comparan las palabras, las fechas y los nombres.",
                    ),
                    SourceOption(
                        text = "Todos los papeles antiguos son falsos.",
                        why = "Una de las copias era buena. Un papel falso no hace falsos a los demás.",
                    ),
                    SourceOption(
                        text = "Podemos elegir la copia que más nos guste.",
                        why = "Elegimos con pistas, no por nuestro gusto.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿La copia buena prueba que Paio era hijo de Soeiro Mendes?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "No. Su padre era un Soeiro, pero quizá no este.",
                        why = "¡Exacto! Muchos hombres tenían el mismo nombre, así que necesitamos más pistas.",
                    ),
                    SourceOption(
                        text = "Sí, porque los dos nombres están en el mismo papel.",
                        why = "Personas que no son de la misma familia pueden estar en el mismo papel.",
                    ),
                    SourceOption(
                        text = "Sí, porque Soares quiere decir hijo de Soeiro.",
                        why = "Es una buena pista, pero había más de un Soeiro.",
                    ),
                ),
            ),
        ),
    ),
    // Leonor y su hermana
    SourceLevel(
        contentId = "28f88858-14cf-444d-aed0-9ae709ff7019",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "¿Qué es extraño en esta historia?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Dórdia sería la esposa del bisnieto de su hermana.",
                        why = "¡Correcto! Ella sería mucho mayor que él. Las edades no encajan.",
                    ),
                    SourceOption(
                        text = "Dos hermanas se casaron.",
                        why = "Dos hermanas pueden casarse, cada una con su marido. Eso no es extraño.",
                    ),
                    SourceOption(
                        text = "Leonor tenía una hermana.",
                        why = "Muchas personas tienen hermanas. Piensa en sus edades.",
                    ),
                ),
            ),
            SourceStep(
                question = "Un escritor tuvo una idea: quizá Leonor era hija de otro hombre con el mismo nombre. ¿Cómo usamos esta idea?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Decimos que es una idea, y buscamos más pistas.",
                        why = "¡Exacto! Una buena idea todavía necesita ser revisada.",
                    ),
                    SourceOption(
                        text = "Decimos que es verdad, porque es una idea inteligente.",
                        why = "Una idea inteligente también puede estar equivocada.",
                    ),
                    SourceOption(
                        text = "Nunca hablamos de ella.",
                        why = "Podemos hablar de ella, si decimos que no estamos seguros.",
                    ),
                ),
            ),
        ),
    ),
    // ¿Otra esposa?
    SourceLevel(
        contentId = "69f4c45d-8d02-41e3-bbdf-7760f1e1b3f9",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "¿Qué podemos decir sobre Teresa?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Quizá fue otra esposa de Pedro.",
                        why = "¡Correcto! Escribimos \"quizá\", y decimos quién nos habló de ella.",
                    ),
                    SourceOption(
                        text = "No existió, porque los libros no tienen su nombre.",
                        why = "Los libros pueden olvidar a personas, y las mujeres fueron olvidadas muchas veces.",
                    ),
                    SourceOption(
                        text = "Ella y Elvira eran la misma persona.",
                        why = "Tienen nombres diferentes, y ninguna pista dice eso.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Por qué debemos tener cuidado con lo que dijeron los vecinos?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Hablaron muchos años después, y la gente puede olvidar.",
                        why = "¡Exacto! Es una buena pista, pero nuestra memoria no es perfecta.",
                    ),
                    SourceOption(
                        text = "Los vecinos de las aldeas nunca dicen la verdad.",
                        why = "Cualquier persona puede decir la verdad. El problema es el tiempo que había pasado.",
                    ),
                    SourceOption(
                        text = "El rey no quería saber nada.",
                        why = "Fue el rey quien mandó hacer las preguntas.",
                    ),
                ),
            ),
        ),
    ),
    // Una hija con el nombre equivocado
    SourceLevel(
        contentId = "4713b5e1-1130-4432-82b4-31c775888bb1",
        kind = "book",
        steps = listOf(
            SourceStep(
                question = "¿Qué está mal en el primer libro?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Una hija de Mem sería Maria Mendes, no Maria Soares.",
                        why = "¡Correcto! El propio nombre nos avisa del error.",
                    ),
                    SourceOption(
                        text = "Nadie se llamaba Maria en esa época.",
                        why = "Muchas mujeres se llamaban Maria.",
                    ),
                    SourceOption(
                        text = "Mem no podía tener hijas.",
                        why = "Ninguna pista dice eso. Mira los apellidos.",
                    ),
                ),
            ),
            SourceStep(
                question = "¿Ahora estamos seguros de que Soeiro Mendes era su padre?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Todavía no. El nombre encaja, pero muchos hombres se llamaban Soeiro.",
                        why = "¡Exacto! Es una respuesta mejor, pero todavía necesitamos más pistas.",
                    ),
                    SourceOption(
                        text = "Sí, porque el nombre encaja.",
                        why = "El nombre ayuda, pero también puede encajar con otros hombres.",
                    ),
                    SourceOption(
                        text = "Sí, porque lo dice un libro antiguo.",
                        why = "El primer libro también es antiguo, y tiene un error.",
                    ),
                ),
            ),
        ),
    ),
    // Tres generaciones
    SourceLevel(
        contentId = "d7c195a7-9778-4812-b2ae-a25a1f6c8dd0",
        kind = "validate",
        steps = listOf(
            SourceStep(
                question = "¿Quiénes eran los padres de Toda?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Ermígio y Vivili.",
                        why = "¡Correcto! Lo dice su propio documento.",
                    ),
                    SourceOption(
                        text = "Egas y Gotinha.",
                        why = "Este libro se escribió más de 600 años después. El documento de ella dice otra cosa.",
                    ),
                    SourceOption(
                        text = "Ermígio y Gotinha.",
                        why = "Mezclar las dos pistas crea una pareja de la que nadie escribió.",
                    ),
                ),
            ),
            SourceStep(
                question = "Viegas quiere decir hijo de Egas. ¿Cómo se llamaba el padre de Gomes?",
                answer = 0,
                options = listOf(
                    SourceOption(
                        text = "Egas.",
                        why = "¡Exacto! Ahora conocemos a los abuelos, a los padres y al hijo: tres generaciones.",
                    ),
                    SourceOption(
                        text = "Gomes.",
                        why = "Gomes es el hijo. Busca la pista en su apellido.",
                    ),
                    SourceOption(
                        text = "Ermígio.",
                        why = "Ermígio era el padre de Toda, así que era el abuelo de Gomes.",
                    ),
                ),
            ),
        ),
    ),
)

fun areYouMyFatherLevelsForLanguage(language: String): List<SourceLevel> = when (language) {
    "pt-BR" -> PtAreYouMyFatherLevels
    "es-ES" -> EsAreYouMyFatherLevels
    else -> EnAreYouMyFatherLevels
}

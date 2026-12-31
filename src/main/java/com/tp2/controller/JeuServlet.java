package com.tp2.controller;

import com.tp2.model.JeuBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Contrôleur MVC (point d'entrée unique) du jeu du Nombre mystérieux.
 * Mappé sur /jeu dans WEB-INF/web.xml.
 */
public class JeuServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String SESSION_ATTR_JEU = "jeuBean";
    private static final String REQ_ATTR_ERREUR = "erreur";
    private static final String PARAM_NOMBRE = "nombre";

    private static final String VUE_JEU = "/jeu.jsp";
    private static final String VUE_FELICITATIONS = "/felicitations.jsp";
    private static final String VUE_PERDU = "/perdu.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(true);
        JeuBean jeuBean = new JeuBean();
        session.setAttribute(SESSION_ATTR_JEU, jeuBean);

        request.getRequestDispatcher(VUE_JEU).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(true);
        JeuBean jeuBean = (JeuBean) session.getAttribute(SESSION_ATTR_JEU);
        if (jeuBean == null) {
            jeuBean = new JeuBean();
            session.setAttribute(SESSION_ATTR_JEU, jeuBean);
        }

        // Si la partie est déjà terminée, rediriger vers la vue correspondante
        if (jeuBean.isTrouve()) {
            request.getRequestDispatcher(VUE_FELICITATIONS).forward(request, response);
            return;
        }
        if (jeuBean.isPerdu()) {
            request.getRequestDispatcher(VUE_PERDU).forward(request, response);
            return;
        }

        String valeurSaisie = request.getParameter(PARAM_NOMBRE);
        Integer proposition = parseProposition(valeurSaisie);

        if (proposition == null) {
            request.setAttribute(REQ_ATTR_ERREUR,
                    "Veuillez saisir un nombre entier compris entre " + JeuBean.MIN + " et " + JeuBean.MAX + ".");
            request.getRequestDispatcher(VUE_JEU).forward(request, response);
            return;
        }

        jeuBean.verifier(proposition);

        String vueCible;
        if (jeuBean.isTrouve()) {
            vueCible = VUE_FELICITATIONS;
        } else if (jeuBean.isPerdu()) {
            vueCible = VUE_PERDU;
        } else {
            vueCible = VUE_JEU;
        }

        request.getRequestDispatcher(vueCible).forward(request, response);
    }

    private Integer parseProposition(String valeurSaisie) {
        if (valeurSaisie == null || valeurSaisie.trim().isEmpty()) {
            return null;
        }
        try {
            int nombre = Integer.parseInt(valeurSaisie.trim());
            if (nombre < JeuBean.MIN || nombre > JeuBean.MAX) {
                return null;
            }
            return nombre;
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}

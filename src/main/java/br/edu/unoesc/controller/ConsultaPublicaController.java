package br.edu.unoesc.controller;

import br.edu.unoesc.dto.LocacaoDTO;
import br.edu.unoesc.service.LocacaoService;
import br.edu.unoesc.service.QRCodeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/consultaPublica")
public class ConsultaPublicaController {

    private final LocacaoService locacaoService;
    private final QRCodeService qrCodeService;

    public ConsultaPublicaController(final LocacaoService locacaoService, final QRCodeService qrCodeService) {
        this.locacaoService = locacaoService;
        this.qrCodeService = qrCodeService;
    }

    @GetMapping("/consultarLocacao")
    public String exibirFormularioConsulta() {
        return "paginas/consulta/consultaPublica";
    }

    @GetMapping("/resultado")
    public String exibirResultadoConsulta(@RequestParam String cpf, Model model) {
        List<LocacaoDTO> locacoes = locacaoService.buscarLocacoesPendentesPorCpf(cpf);

        Map<Integer, String> qrCodes = new HashMap<>();
        for (LocacaoDTO locacao : locacoes) {
            qrCodes.put(locacao.id(), qrCodeService.gerarQrCode(locacao));
        }

        model.addAttribute("cpf", cpf);
        model.addAttribute("locacoes", locacoes);
        model.addAttribute("qrCodes", qrCodes);

        return "paginas/consulta/consultaPublica";
    }
}